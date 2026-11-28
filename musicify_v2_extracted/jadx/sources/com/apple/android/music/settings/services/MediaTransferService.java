package com.apple.android.music.settings.services;

import F.C1094b;
import F9.d;
import J3.C1332d;
import N6.f;
import Nj.C1699g;
import Nj.Y;
import Xj.c;
import android.app.IntentService;
import android.content.Intent;
import android.os.Process;
import android.os.StatFs;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.D0;
import com.apple.android.music.download.g;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.util.HlsDownloadInfo;
import com.apple.android.music.playback.util.SubscriptionAssetFileProcessor;
import com.apple.android.music.settings.events.MediaTransferProgressEvent;
import com.apple.android.music.settings.events.MediaTransferStatusEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.l;
import p202ja.F;
import p379s8.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class MediaTransferService extends IntentService {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static g f49219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static b f49220f = b.NO_TRANSFER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f49221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p248lh.b f49222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1094b f49223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49224d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f49225a;

        public a(g gVar, g gVar2) {
            this.f49225a = gVar2;
        }

        public static void b(File file, File file2) throws Throwable {
            FileOutputStream fileOutputStream;
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[1048576];
                        while (true) {
                            int i10 = fileInputStream2.read(bArr);
                            if (i10 <= 0) {
                                fileInputStream2.close();
                                fileOutputStream.close();
                                return;
                            }
                            fileOutputStream.write(bArr, 0, i10);
                        }
                    } catch (FileNotFoundException e10) {
                        e = e10;
                        fileInputStream = fileInputStream2;
                        try {
                            g gVar = MediaTransferService.f49219e;
                            e.getMessage();
                            fileInputStream.close();
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream.close();
                            fileOutputStream.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = fileInputStream2;
                        fileInputStream.close();
                        fileOutputStream.close();
                        throw th;
                    }
                } catch (FileNotFoundException e11) {
                    e = e11;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
            } catch (FileNotFoundException e12) {
                e = e12;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        }

        public final boolean a(File file, File file2, AtomicLong atomicLong, AtomicInteger atomicInteger) throws Throwable {
            AtomicLong atomicLong2;
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                g gVar = MediaTransferService.f49219e;
                MediaTransferService mediaTransferService = MediaTransferService.this;
                for (File file3 : fileArrListFiles) {
                    if (Thread.interrupted()) {
                        mediaTransferService.f49222b.f(new MediaTransferStatusEvent(true, MediaTransferStatusEvent.a.CANCELLED));
                        return false;
                    }
                    try {
                        try {
                            File file4 = new File(file2, file3.getName());
                            if (file3.isDirectory() || !file4.createNewFile()) {
                                atomicLong2 = atomicLong;
                            } else {
                                FileChannel channel = new FileInputStream(file3).getChannel();
                                FileChannel channel2 = new FileOutputStream(file4).getChannel();
                                if (channel.size() >= 102400000) {
                                    b(file3, file4);
                                } else {
                                    channel.transferTo(0L, channel.size(), channel2);
                                }
                                atomicLong2 = atomicLong;
                                try {
                                    atomicLong2.set(atomicLong.get() + file4.length());
                                    if (HlsDownloadInfo.downloadInfoFileName.equals(file4.getName())) {
                                        HlsDownloadInfo.Companion companion = HlsDownloadInfo.INSTANCE;
                                        HlsDownloadInfo hlsDownloadInfoDeserializing = companion.deserializing(file2);
                                        companion.serializing(file2, new HlsDownloadInfo(file2.getPath(), hlsDownloadInfoDeserializing.getMasterManifest(), hlsDownloadInfoDeserializing.getPlaylistManifest(), hlsDownloadInfoDeserializing.getAssetFilename(), hlsDownloadInfoDeserializing.getVariantIndex(), hlsDownloadInfoDeserializing.getAssetSize()));
                                    }
                                } catch (FileNotFoundException e10) {
                                    e = e10;
                                    g gVar2 = MediaTransferService.f49219e;
                                    e.toString();
                                    mediaTransferService.f49223c.add(file3.getName());
                                } catch (IOException e11) {
                                    e = e11;
                                    g gVar3 = MediaTransferService.f49219e;
                                    e.toString();
                                    mediaTransferService.f49223c.add(file3.getName());
                                }
                            }
                        } catch (ClosedByInterruptException e12) {
                            g gVar4 = MediaTransferService.f49219e;
                            e12.toString();
                            mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.CANCELLED));
                            return false;
                        }
                    } catch (FileNotFoundException e13) {
                        e = e13;
                        atomicLong2 = atomicLong;
                    } catch (IOException e14) {
                        e = e14;
                        atomicLong2 = atomicLong;
                    }
                    if (file3.getName().endsWith(".mp4") || file3.getName().endsWith(MediaAssetInfo.FILE_EXTENSION)) {
                        p248lh.b bVar = mediaTransferService.f49222b;
                        atomicLong2.get();
                        file3.getName();
                        int i10 = atomicInteger.get();
                        int i11 = mediaTransferService.f49224d;
                        MediaTransferProgressEvent mediaTransferProgressEvent = new MediaTransferProgressEvent();
                        mediaTransferProgressEvent.f49120a = i10;
                        mediaTransferProgressEvent.f49122c = i11;
                        mediaTransferProgressEvent.f49121b = this.f49225a;
                        bVar.f(mediaTransferProgressEvent);
                        atomicInteger.incrementAndGet();
                    }
                }
            }
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:106:0x0209  */
        /* JADX WARN: Code duplicated, block: B:108:0x020d  */
        /* JADX WARN: Code duplicated, block: B:112:0x021d A[Catch: IOException -> 0x0243, TRY_LEAVE, TryCatch #1 {IOException -> 0x0243, blocks: (B:110:0x0217, B:112:0x021d), top: B:149:0x0217 }] */
        /* JADX WARN: Code duplicated, block: B:118:0x0250  */
        /* JADX WARN: Code duplicated, block: B:119:0x0253  */
        /* JADX WARN: Code duplicated, block: B:123:0x0290  */
        /* JADX WARN: Code duplicated, block: B:125:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:127:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:129:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:131:0x02d0  */
        /* JADX WARN: Code duplicated, block: B:132:0x02d7  */
        /* JADX WARN: Code duplicated, block: B:133:0x02de  */
        /* JADX WARN: Code duplicated, block: B:136:0x02e6  */
        /* JADX WARN: Code duplicated, block: B:139:0x02f5  */
        /* JADX WARN: Code duplicated, block: B:149:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:112:0x021d, please report this as an issue */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            boolean zA;
            boolean z10;
            b bVar;
            File fileB;
            Ma.b.EnumC0117b enumC0117b;
            boolean zBooleanValue;
            C1094b c1094b;
            f.a aVar;
            MediaLibrary mediaLibraryD0;
            MediaTransferStatusEvent.a aVar2;
            boolean z11 = true;
            MediaTransferService mediaTransferService = MediaTransferService.this;
            Process.setThreadPriority(10);
            try {
                g gVar = g.SDCARD;
                g gVar2 = MediaTransferService.f49219e;
                File fileE = j.e();
                g gVar3 = g.APPSPACE;
                File fileE2 = gVar3 == gVar ? j.e() : new File(mediaTransferService.getApplicationContext().getNoBackupFilesDir(), GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
                if (fileE == null) {
                    mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.FAIL_FILE_NOT_FOUND));
                    return;
                }
                if (fileE2 == null) {
                    mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.FAIL_FILE_NOT_FOUND));
                    return;
                }
                if (!fileE.exists()) {
                    mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.FAIL_IOEXCEPTION));
                    return;
                }
                File fileB2 = com.apple.android.music.download.a.b(mediaTransferService.getApplicationContext());
                if (fileB2 == null || !fileB2.exists()) {
                    mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.FAIL_IOEXCEPTION));
                    return;
                }
                g storageLocation = this.f49225a;
                if (storageLocation != gVar) {
                    if (storageLocation != gVar3) {
                        mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.FAIL_WRONGFOLDER));
                        return;
                    }
                    fileE = fileE2;
                }
                b bVar2 = b.ONGOING;
                if (bVar2 == b.PAUSED) {
                    throw new RuntimeException("Illegal progress state for media transfer - ProgressState.PAUSED ");
                }
                MediaTransferService.f49220f = bVar2;
                try {
                    for (File file : MediaTransferService.b(fileB2)) {
                        File file2 = fileB2.exists() ? new File(fileB2, file.getName().replace("sinf1", "sinf2")) : null;
                        FileInputStream fileInputStream = new FileInputStream(file);
                        byte[] bArr = new byte[(int) file.length()];
                        fileInputStream.read(bArr);
                        fileInputStream.close();
                        FileInputStream fileInputStream2 = new FileInputStream(file2);
                        byte[] bArr2 = new byte[(int) file2.length()];
                        fileInputStream2.read(bArr2);
                        fileInputStream2.close();
                        new SubscriptionAssetFileProcessor(fileB2.exists() ? new File(fileB2, file.getName().split(".sinf1")[0]) : null).processAsset(Collections.singletonMap(1, bArr), Collections.singletonMap(1, bArr2));
                        file.delete();
                        file2.delete();
                    }
                } catch (FileNotFoundException e10) {
                    e10.printStackTrace();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
                mediaTransferService.f49221a = MediaTransferService.a(fileB2);
                boolean zMkdir = !fileE.exists() ? fileE.mkdir() : true;
                if (fileE.exists()) {
                    File file3 = new File(fileE, ".nomedia");
                    if (!file3.exists()) {
                        try {
                            file3.createNewFile();
                        } catch (IOException e12) {
                            g gVar4 = MediaTransferService.f49219e;
                            e12.toString();
                        }
                    }
                }
                if (!zMkdir) {
                    g gVar5 = MediaTransferService.f49219e;
                }
                if (mediaTransferService.f49221a <= new StatFs(fileE.getAbsolutePath()).getAvailableBytes()) {
                    mediaTransferService.f49224d = j.f(fileB2);
                    AtomicInteger atomicInteger = new AtomicInteger(1);
                    AtomicLong atomicLong = new AtomicLong();
                    zA = a(fileB2, fileE, atomicLong, atomicInteger);
                    if (zA) {
                        File file4 = new File(fileB2, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase());
                        if (file4.exists()) {
                            File[] fileArrListFiles = file4.listFiles();
                            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                                z10 = true;
                                zA = true;
                            } else {
                                File file5 = new File(fileE, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase());
                                if (file5.exists() ? file5.isDirectory() : file5.mkdir()) {
                                    int length = fileArrListFiles.length;
                                    boolean zA2 = true;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < length) {
                                            File file6 = fileArrListFiles[i10];
                                            if (file6.isDirectory()) {
                                                z10 = z11;
                                                File file7 = new File(file5, file6.getName());
                                                if (file7.exists() || file7.mkdir()) {
                                                    zA2 = a(file6, file7, atomicLong, atomicInteger);
                                                    if (!zA2) {
                                                    }
                                                }
                                            } else {
                                                z10 = z11;
                                            }
                                            i10++;
                                            z11 = z10;
                                        } else {
                                            z10 = z11;
                                        }
                                        zA = zA2;
                                    }
                                }
                                zA = false;
                            }
                        } else {
                            zA = true;
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                    bVar = b.COMPLETE;
                    if (bVar != b.PAUSED) {
                        throw new RuntimeException("Illegal progress state for media transfer - ProgressState.PAUSED ");
                    }
                    MediaTransferService.f49220f = bVar;
                    if (zA) {
                        fileB = com.apple.android.music.download.a.b(mediaTransferService.getApplicationContext());
                        if (fileB != null) {
                            try {
                                if (fileB.exists()) {
                                    fileB.getAbsolutePath();
                                    File file8 = new File(fileB.getAbsolutePath() + System.currentTimeMillis());
                                    fileB.renameTo(file8);
                                    j.c(file8);
                                }
                            } catch (IOException e13) {
                                g gVar6 = MediaTransferService.f49219e;
                                fileB.getAbsolutePath();
                                e13.toString();
                            }
                        }
                        if (storageLocation == g.APPSPACE) {
                            enumC0117b = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE;
                        } else {
                            enumC0117b = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_SD_CARD;
                        }
                        String location = enumC0117b.toString();
                        l.g(location, "location");
                        l.g(storageLocation, "storageLocation");
                        c cVar = Y.f13596a;
                        zBooleanValue = ((Boolean) C1699g.d(Xj.b.f26480b, new F(location, storageLocation, null))).booleanValue();
                        mediaTransferService.getApplicationContext();
                        fileE.getAbsolutePath();
                        c1094b = mediaTransferService.f49223c;
                        aVar = new f.a();
                        aVar.f13178c = N6.g.a.Downloaded;
                        aVar.f13181f = false;
                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                        if (mediaLibraryD0 != null) {
                            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(new f(aVar)).f(new C1332d(c1094b, mediaLibraryD0)).j(new d(2), new D0().a());
                        }
                        if (!zBooleanValue) {
                            mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.FAIL_IOEXCEPTION));
                            return;
                        }
                        if (mediaTransferService.f49224d == 0) {
                            aVar2 = MediaTransferStatusEvent.a.SUCCESS_NO_CONTENT;
                            if (enumC0117b == Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE) {
                                aVar2.g(R.string.mediatransfer_success_title_storage_location_changed_device_storage);
                            } else {
                                aVar2.g(R.string.mediatransfer_success_title_storage_location_changed_sd_card);
                            }
                        } else {
                            aVar2 = MediaTransferStatusEvent.a.SUCCESS;
                        }
                        if (mediaTransferService.f49223c.f3586c > 0) {
                            aVar2 = MediaTransferStatusEvent.a.PARTIAL_SUCCESS;
                        }
                        mediaTransferService.f49222b.f(new MediaTransferStatusEvent(z10, aVar2));
                    }
                }
                g gVar7 = MediaTransferService.f49219e;
                mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.FAIL_NO_SPACE));
                z10 = true;
                zA = false;
                bVar = b.COMPLETE;
                if (bVar != b.PAUSED) {
                    throw new RuntimeException("Illegal progress state for media transfer - ProgressState.PAUSED ");
                }
                MediaTransferService.f49220f = bVar;
                if (zA) {
                    fileB = com.apple.android.music.download.a.b(mediaTransferService.getApplicationContext());
                    if (fileB != null) {
                        if (fileB.exists()) {
                            fileB.getAbsolutePath();
                            File file9 = new File(fileB.getAbsolutePath() + System.currentTimeMillis());
                            fileB.renameTo(file9);
                            j.c(file9);
                        }
                    }
                    if (storageLocation == g.APPSPACE) {
                        enumC0117b = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE;
                    } else {
                        enumC0117b = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_SD_CARD;
                    }
                    String location2 = enumC0117b.toString();
                    l.g(location2, "location");
                    l.g(storageLocation, "storageLocation");
                    c cVar2 = Y.f13596a;
                    zBooleanValue = ((Boolean) C1699g.d(Xj.b.f26480b, new F(location2, storageLocation, null))).booleanValue();
                    mediaTransferService.getApplicationContext();
                    fileE.getAbsolutePath();
                    c1094b = mediaTransferService.f49223c;
                    aVar = new f.a();
                    aVar.f13178c = N6.g.a.Downloaded;
                    aVar.f13181f = false;
                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 != null) {
                        ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(new f(aVar)).f(new C1332d(c1094b, mediaLibraryD0)).j(new d(2), new D0().a());
                    }
                    if (!zBooleanValue) {
                        mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.FAIL_IOEXCEPTION));
                        return;
                    }
                    if (mediaTransferService.f49224d == 0) {
                        aVar2 = MediaTransferStatusEvent.a.SUCCESS_NO_CONTENT;
                        if (enumC0117b == Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE) {
                            aVar2.g(R.string.mediatransfer_success_title_storage_location_changed_device_storage);
                        } else {
                            aVar2.g(R.string.mediatransfer_success_title_storage_location_changed_sd_card);
                        }
                    } else {
                        aVar2 = MediaTransferStatusEvent.a.SUCCESS;
                    }
                    if (mediaTransferService.f49223c.f3586c > 0) {
                        aVar2 = MediaTransferStatusEvent.a.PARTIAL_SUCCESS;
                    }
                    mediaTransferService.f49222b.f(new MediaTransferStatusEvent(z10, aVar2));
                }
            } catch (IOException unused) {
                mediaTransferService.f49222b.f(new MediaTransferStatusEvent(false, MediaTransferStatusEvent.a.FAIL_FILE_NOT_FOUND));
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b COMPLETE;
        public static final b ERROR;
        public static final b FORCED_PAUSE;
        public static final b NO_TRANSFER;
        public static final b ONGOING;
        public static final b PAUSED;

        static {
            b bVar = new b("NO_TRANSFER", 0);
            NO_TRANSFER = bVar;
            b bVar2 = new b("ONGOING", 1);
            ONGOING = bVar2;
            b bVar3 = new b("PAUSED", 2);
            PAUSED = bVar3;
            b bVar4 = new b("FORCED_PAUSE", 3);
            FORCED_PAUSE = bVar4;
            b bVar5 = new b("COMPLETE", 4);
            COMPLETE = bVar5;
            b bVar6 = new b("ERROR", 5);
            ERROR = bVar6;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public MediaTransferService() {
        super("MediaTransferService");
        this.f49221a = 0L;
        this.f49222b = p248lh.b.b();
        this.f49223c = new C1094b(null);
    }

    public static long a(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        long jA = 0;
        for (File file2 : file.listFiles()) {
            jA += a(file2);
        }
        return jA;
    }

    public static ArrayList b(File file) {
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                if (file2.getName().endsWith(".sinf1")) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) throws Throwable {
        String stringExtra = intent.getStringExtra("media_transfer_event");
        if (!"value_start_transfer".equals(stringExtra)) {
            if ("value_cancel_transfer".equals(stringExtra) && f49220f == b.ONGOING) {
                throw null;
            }
            return;
        }
        g gVarValueOf = g.valueOf(intent.getStringExtra("destinationLocation"));
        g gVar = g.APPSPACE;
        if (gVarValueOf == gVar) {
            gVar = g.SDCARD;
        }
        this.f49223c.clear();
        f49219e = gVarValueOf;
        new a(gVar, gVarValueOf).run();
    }
}
