package p870s8;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.util.SubscriptionAssetFileProcessor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.channels.FileChannel;
import p603dc.C18088c;
import p881t8.C23300a;

/* JADX INFO: renamed from: s8.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23129k {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f77231a = 0;

    /* JADX INFO: renamed from: a */
    public static File m29430a(String str) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (AppleMusicApplication.C10541a.m15193a().getExternalFilesDir(null) == null) {
            return null;
        }
        File file = new File(AppleMusicApplication.C10541a.m15193a().getExternalFilesDir(null).getAbsolutePath() + "/" + str);
        if (!file.isDirectory()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: b */
    public static C23300a m29431b(String str) throws IOException, ClassNotFoundException {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        FileInputStream fileInputStreamOpenFileInput = AppleMusicApplication.C10541a.m15193a().openFileInput("asset_data_" + str);
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
        try {
            return (C23300a) objectInputStream.readObject();
        } finally {
            fileInputStreamOpenFileInput.close();
            objectInputStream.close();
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m29432c(File file, File file2) throws IOException {
        FileChannel channel = new FileInputStream(file).getChannel();
        FileChannel channel2 = new FileOutputStream(file2).getChannel();
        long j10 = 0;
        while (true) {
            try {
                long jTransferTo = channel.transferTo(j10, 8192L, channel2);
                if (jTransferTo <= 0) {
                    break;
                }
                j10 += jTransferTo;
            } catch (Throwable th2) {
                channel.close();
                channel2.close();
                throw th2;
            }
        }
        channel.close();
        channel2.close();
        if (file2.length() <= 0) {
            return false;
        }
        file.delete();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static void m29433d(Context context, File file, String str) {
        C23300a c23300aM29431b;
        Exception e10;
        File fileM16285a;
        File file2 = null;
        try {
            c23300aM29431b = m29431b(str);
            if (c23300aM29431b != null) {
                try {
                    c23300aM29431b.f77905a = context;
                    Song song = new Song();
                    song.setId(null);
                    song.setPlaybackEndPointType(3);
                    C12357a c12357a = C12357a.f44236a;
                    fileM16285a = C12348a.m16285a(c23300aM29431b.f77905a, song);
                    try {
                        if (m29432c(file, fileM16285a)) {
                            try {
                                new SubscriptionAssetFileProcessor(fileM16285a).processAsset(null, null);
                                fileM16285a.getAbsolutePath();
                                fileM16285a.length();
                                throw null;
                            } catch (Exception e11) {
                                C18088c.m24076c(e11);
                            }
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        C18088c.m24076c(e10);
                        file2 = fileM16285a;
                        file.delete();
                        if (file2 != null) {
                            file2.delete();
                        }
                        if (c23300aM29431b != null) {
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                            AppleMusicApplication.C10541a.m15193a().deleteFile("asset_data_null");
                            new BaseContentItem(0);
                        }
                    }
                } catch (Exception e13) {
                    e10 = e13;
                    fileM16285a = null;
                }
                file2 = fileM16285a;
            }
        } catch (Exception e14) {
            c23300aM29431b = null;
            e10 = e14;
            fileM16285a = null;
        }
        file.delete();
        if (file2 != null) {
            file2.delete();
        }
        if (c23300aM29431b != null) {
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a().deleteFile("asset_data_null");
            new BaseContentItem(0);
        }
    }
}
