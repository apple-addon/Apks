package D8;

import Gj.C1150b;
import J3.B;
import Qj.o0;
import Qj.q0;
import Uj.C2505d;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p202ja.J;
import p379s8.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f2756c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2505d f2757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f2758b = q0.b(0, 0, null, 7);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f2760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f2761c;

        public a(String str, b state, String str2) {
            l.g(state, "state");
            this.f2759a = str;
            this.f2760b = state;
            this.f2761c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f2759a, aVar.f2759a) && this.f2760b == aVar.f2760b && l.c(this.f2761c, aVar.f2761c);
        }

        public final int hashCode() {
            int iHashCode = (this.f2760b.hashCode() + (this.f2759a.hashCode() * 31)) * 31;
            String str = this.f2761c;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LyricsDownloadState(id=");
            sb2.append(this.f2759a);
            sb2.append(", state=");
            sb2.append(this.f2760b);
            sb2.append(", filePath=");
            return B.a(sb2, this.f2761c, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b FAILED;
        public static final b SUCCESS;

        static {
            b bVar = new b("SUCCESS", 0);
            SUCCESS = bVar;
            b bVar2 = new b("FAILED", 1);
            FAILED = bVar2;
            b[] bVarArr = {bVar, bVar2};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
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

    public c(C2505d c2505d) {
        this.f2757a = c2505d;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(c cVar, String str, String adamId, p150gi.c cVar2) {
        e eVar;
        Context context;
        String str2;
        File fileB;
        Context context2;
        String str3;
        String string;
        String str4;
        String path;
        PrintWriter printWriter;
        cVar.getClass();
        if (cVar2 instanceof e) {
            eVar = (e) cVar2;
            int i10 = eVar.f2774g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f2774g = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(cVar, cVar2);
            }
        } else {
            eVar = new e(cVar, cVar2);
        }
        Object obj = eVar.f2772e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f2774g;
        if (i11 == 0) {
            r.b(obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            File fileB2 = com.apple.android.music.download.a.b(contextA);
            J j10 = J.f60481a;
            eVar.f2768a = str;
            eVar.f2769b = adamId;
            eVar.f2770c = contextA;
            eVar.f2771d = fileB2;
            eVar.f2774g = 1;
            Enum enumB = j10.b(eVar);
            if (enumB != aVar) {
                context = contextA;
                obj = enumB;
                str2 = str;
                fileB = fileB2;
            }
            return aVar;
        }
        if (i11 == 1) {
            fileB = eVar.f2771d;
            Context context3 = eVar.f2770c;
            String str5 = eVar.f2769b;
            str2 = eVar.f2768a;
            r.b(obj);
            context = context3;
            adamId = str5;
        } else {
            if (i11 == 2) {
                context2 = eVar.f2770c;
                adamId = eVar.f2769b;
                str3 = eVar.f2768a;
                r.b(obj);
                J j11 = J.f60481a;
                string = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE.toString();
                l.f(string, "toString(...)");
                eVar.f2768a = str3;
                eVar.f2769b = adamId;
                eVar.f2770c = context2;
                eVar.f2774g = 3;
                j11.getClass();
                if (J.i(string, eVar) != aVar) {
                    str4 = str3;
                }
                return aVar;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context2 = eVar.f2770c;
            adamId = eVar.f2769b;
            str4 = eVar.f2768a;
            r.b(obj);
        }
        fileB = com.apple.android.music.download.a.b(context2);
        str2 = str4;
        if (fileB != null && (path = fileB.getPath()) != null && path.length() != 0) {
            try {
                String path2 = fileB.getPath();
                String str6 = File.separator;
                l.g(adamId, "adamId");
                File file = new File(path2 + str6 + adamId.concat("_lyrics.txt"));
                printWriter = new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), C1150b.f5517b), C.ROLE_FLAG_EASY_TO_READ));
                try {
                    printWriter.println(str2);
                    Unit unit = Unit.f62964a;
                    printWriter.close();
                    return file.getAbsolutePath();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        Bd.c.g(printWriter, th2);
                        throw th3;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
        com.apple.android.music.download.g gVar = (com.apple.android.music.download.g) obj;
        if (fileB == null && gVar == com.apple.android.music.download.g.SDCARD && j.h()) {
            J j12 = J.f60481a;
            com.apple.android.music.download.g gVar2 = com.apple.android.music.download.g.APPSPACE;
            eVar.f2768a = str2;
            eVar.f2769b = adamId;
            eVar.f2770c = context;
            eVar.f2771d = null;
            eVar.f2774g = 2;
            j12.getClass();
            if (J.j(gVar2, eVar) != aVar) {
                context2 = context;
                str3 = str2;
                J j13 = J.f60481a;
                string = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE.toString();
                l.f(string, "toString(...)");
                eVar.f2768a = str3;
                eVar.f2769b = adamId;
                eVar.f2770c = context2;
                eVar.f2774g = 3;
                j13.getClass();
                if (J.i(string, eVar) != aVar) {
                    str4 = str3;
                    fileB = com.apple.android.music.download.a.b(context2);
                    str2 = str4;
                }
            }
            return aVar;
        }
        if (fileB != null) {
            String path3 = fileB.getPath();
            String str7 = File.separator;
            l.g(adamId, "adamId");
            File file2 = new File(path3 + str7 + adamId.concat("_lyrics.txt"));
            printWriter = new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2), C1150b.f5517b), C.ROLE_FLAG_EASY_TO_READ));
            printWriter.println(str2);
            Unit unit2 = Unit.f62964a;
            printWriter.close();
            return file2.getAbsolutePath();
        }
        return null;
    }
}
