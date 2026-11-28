package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.util.AtomicFile;
import com.google.android.exoplayer2.util.Util;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class ActionFile {
    private static final int VERSION = 0;
    private final AtomicFile atomicFile;

    public ActionFile(File file) {
        this.atomicFile = new AtomicFile(file);
    }

    private static String generateDownloadId(Uri uri, String str) {
        return str != null ? str : uri.toString();
    }

    private static DownloadRequest readDownloadRequest(DataInputStream dataInputStream) throws IOException {
        byte[] bArr;
        boolean z10;
        int i10;
        String utf = dataInputStream.readUTF();
        int i11 = dataInputStream.readInt();
        Uri uri = Uri.parse(dataInputStream.readUTF());
        boolean z11 = dataInputStream.readBoolean();
        int i12 = dataInputStream.readInt();
        String utf2 = null;
        if (i12 != 0) {
            byte[] bArr2 = new byte[i12];
            dataInputStream.readFully(bArr2);
            bArr = bArr2;
        } else {
            bArr = null;
        }
        int i13 = 1;
        if (i11 == 0 && DownloadRequest.TYPE_PROGRESSIVE.equals(utf)) {
            i10 = 0;
            z10 = true;
        } else {
            z10 = false;
            i10 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (!z10) {
            int i14 = dataInputStream.readInt();
            for (int i15 = i10; i15 < i14; i15++) {
                arrayList.add(readKey(utf, i11, dataInputStream));
            }
        }
        if (i11 >= 2 || (!DownloadRequest.TYPE_DASH.equals(utf) && !DownloadRequest.TYPE_HLS.equals(utf) && !DownloadRequest.TYPE_SS.equals(utf))) {
            i13 = i10;
        }
        if (i13 == 0 && dataInputStream.readBoolean()) {
            utf2 = dataInputStream.readUTF();
        }
        String strGenerateDownloadId = i11 < 3 ? generateDownloadId(uri, utf2) : dataInputStream.readUTF();
        if (z11) {
            throw new DownloadRequest.UnsupportedRequestException();
        }
        return new DownloadRequest(strGenerateDownloadId, utf, uri, arrayList, utf2, bArr);
    }

    private static StreamKey readKey(String str, int i10, DataInputStream dataInputStream) throws IOException {
        int i11;
        int i12;
        int i13;
        if ((DownloadRequest.TYPE_HLS.equals(str) || DownloadRequest.TYPE_SS.equals(str)) && i10 == 0) {
            i11 = dataInputStream.readInt();
            i12 = dataInputStream.readInt();
            i13 = 0;
        } else {
            int i14 = dataInputStream.readInt();
            int i15 = dataInputStream.readInt();
            int i16 = dataInputStream.readInt();
            i13 = i14;
            i11 = i15;
            i12 = i16;
        }
        return new StreamKey(i13, i11, i12);
    }

    public void delete() {
        this.atomicFile.delete();
    }

    public boolean exists() {
        return this.atomicFile.exists();
    }

    public DownloadRequest[] load() throws IOException {
        if (!exists()) {
            return new DownloadRequest[0];
        }
        try {
            InputStream inputStreamOpenRead = this.atomicFile.openRead();
            DataInputStream dataInputStream = new DataInputStream(inputStreamOpenRead);
            int i10 = dataInputStream.readInt();
            if (i10 > 0) {
                throw new IOException("Unsupported action file version: " + i10);
            }
            int i11 = dataInputStream.readInt();
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < i11; i12++) {
                try {
                    arrayList.add(readDownloadRequest(dataInputStream));
                } catch (DownloadRequest.UnsupportedRequestException unused) {
                }
            }
            DownloadRequest[] downloadRequestArr = (DownloadRequest[]) arrayList.toArray(new DownloadRequest[0]);
            Util.closeQuietly(inputStreamOpenRead);
            return downloadRequestArr;
        } catch (Throwable th2) {
            Util.closeQuietly((Closeable) null);
            throw th2;
        }
    }
}
