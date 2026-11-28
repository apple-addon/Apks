package p074D8;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.download.EnumC12368g;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p149Gj.C1711b;
import p195J3.C2446B;
import p263Ma.C3677b;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p436Uj.C6877d;
import p679hi.InterfaceC18961a;
import p712ja.C19383J;
import p870s8.C23128j;

/* JADX INFO: renamed from: D8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0818c {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f2758c = 0;

    /* JADX INFO: renamed from: a */
    public final C6877d f2759a;

    /* JADX INFO: renamed from: b */
    public final C4881o0 f2760b = C4885q0.m7125b(0, 0, null, 7);

    /* JADX INFO: renamed from: D8.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f2761a;

        /* JADX INFO: renamed from: b */
        public final b f2762b;

        /* JADX INFO: renamed from: c */
        public final String f2763c;

        public a(String str, b state, String str2) {
            C19981l.m26525g(state, "state");
            this.f2761a = str;
            this.f2762b = state;
            this.f2763c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f2761a, aVar.f2761a) && this.f2762b == aVar.f2762b && C19981l.m26521c(this.f2763c, aVar.f2763c);
        }

        public final int hashCode() {
            int iHashCode = (this.f2762b.hashCode() + (this.f2761a.hashCode() * 31)) * 31;
            String str = this.f2763c;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LyricsDownloadState(id=");
            sb2.append(this.f2761a);
            sb2.append(", state=");
            sb2.append(this.f2762b);
            sb2.append(", filePath=");
            return C2446B.m3847a(sb2, this.f2763c, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: D8.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(bVarArr);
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

    public C0818c(C6877d c6877d) {
        this.f2759a = c6877d;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m1464a(C0818c c0818c, String str, String adamId, AbstractC18775c abstractC18775c) {
        C0820e c0820e;
        Context context;
        String str2;
        File fileM16286b;
        Context context2;
        String str3;
        String string;
        String str4;
        String path;
        PrintWriter printWriter;
        c0818c.getClass();
        if (abstractC18775c instanceof C0820e) {
            c0820e = (C0820e) abstractC18775c;
            int i10 = c0820e.f2776g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0820e.f2776g = i10 - Integer.MIN_VALUE;
            } else {
                c0820e = new C0820e(c0818c, abstractC18775c);
            }
        } else {
            c0820e = new C0820e(c0818c, abstractC18775c);
        }
        Object obj = c0820e.f2774e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0820e.f2776g;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            File fileM16286b2 = C12348a.m16286b(contextM15193a);
            C19383J c19383j = C19383J.f62054a;
            c0820e.f2770a = str;
            c0820e.f2771b = adamId;
            c0820e.f2772c = contextM15193a;
            c0820e.f2773d = fileM16286b2;
            c0820e.f2776g = 1;
            Enum enumM25695b = c19383j.m25695b(c0820e);
            if (enumM25695b != enumC18475a) {
                context = contextM15193a;
                obj = enumM25695b;
                str2 = str;
                fileM16286b = fileM16286b2;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            fileM16286b = c0820e.f2773d;
            Context context3 = c0820e.f2772c;
            String str5 = c0820e.f2771b;
            str2 = c0820e.f2770a;
            C8541r.m11034b(obj);
            context = context3;
            adamId = str5;
        } else {
            if (i11 == 2) {
                context2 = c0820e.f2772c;
                adamId = c0820e.f2771b;
                str3 = c0820e.f2770a;
                C8541r.m11034b(obj);
                C19383J c19383j2 = C19383J.f62054a;
                string = C3677b.b.DOWNLOAD_LOCATION_INTERNAL_STORAGE.toString();
                C19981l.m26524f(string, "toString(...)");
                c0820e.f2770a = str3;
                c0820e.f2771b = adamId;
                c0820e.f2772c = context2;
                c0820e.f2776g = 3;
                c19383j2.getClass();
                if (C19383J.m25693i(string, c0820e) != enumC18475a) {
                    str4 = str3;
                }
                return enumC18475a;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context2 = c0820e.f2772c;
            adamId = c0820e.f2771b;
            str4 = c0820e.f2770a;
            C8541r.m11034b(obj);
        }
        fileM16286b = C12348a.m16286b(context2);
        str2 = str4;
        if (fileM16286b != null && (path = fileM16286b.getPath()) != null && path.length() != 0) {
            try {
                String path2 = fileM16286b.getPath();
                String str6 = File.separator;
                C19981l.m26525g(adamId, "adamId");
                File file = new File(path2 + str6 + adamId.concat("_lyrics.txt"));
                printWriter = new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), C1711b.f5563b), C16311C.ROLE_FLAG_EASY_TO_READ));
                try {
                    printWriter.println(str2);
                    Unit unit = Unit.f64582a;
                    printWriter.close();
                    return file.getAbsolutePath();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C0354c.m563g(printWriter, th2);
                        throw th3;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
        EnumC12368g enumC12368g = (EnumC12368g) obj;
        if (fileM16286b == null && enumC12368g == EnumC12368g.SDCARD && C23128j.m29427h()) {
            C19383J c19383j3 = C19383J.f62054a;
            EnumC12368g enumC12368g2 = EnumC12368g.APPSPACE;
            c0820e.f2770a = str2;
            c0820e.f2771b = adamId;
            c0820e.f2772c = context;
            c0820e.f2773d = null;
            c0820e.f2776g = 2;
            c19383j3.getClass();
            if (C19383J.m25694j(enumC12368g2, c0820e) != enumC18475a) {
                context2 = context;
                str3 = str2;
                C19383J c19383j4 = C19383J.f62054a;
                string = C3677b.b.DOWNLOAD_LOCATION_INTERNAL_STORAGE.toString();
                C19981l.m26524f(string, "toString(...)");
                c0820e.f2770a = str3;
                c0820e.f2771b = adamId;
                c0820e.f2772c = context2;
                c0820e.f2776g = 3;
                c19383j4.getClass();
                if (C19383J.m25693i(string, c0820e) != enumC18475a) {
                    str4 = str3;
                    fileM16286b = C12348a.m16286b(context2);
                    str2 = str4;
                }
            }
            return enumC18475a;
        }
        if (fileM16286b != null) {
            String path3 = fileM16286b.getPath();
            String str7 = File.separator;
            C19981l.m26525g(adamId, "adamId");
            File file2 = new File(path3 + str7 + adamId.concat("_lyrics.txt"));
            printWriter = new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2), C1711b.f5563b), C16311C.ROLE_FLAG_EASY_TO_READ));
            printWriter.println(str2);
            Unit unit2 = Unit.f64582a;
            printWriter.close();
            return file2.getAbsolutePath();
        }
        return null;
    }
}
