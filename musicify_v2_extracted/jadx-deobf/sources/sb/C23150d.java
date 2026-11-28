package sb;

import ai.C8535l;
import ai.C8543t;
import com.google.android.gms.internal.measurement.C17167h0;
import p361R4.C5005b;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: sb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23150d {

    /* JADX INFO: renamed from: a */
    public static final b f77308a = b.OkHttp;

    /* JADX INFO: renamed from: b */
    public static final C8543t f77309b = C8535l.m11031b(new C5005b(4));

    /* JADX INFO: renamed from: sb.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC23149c m29470a() {
            return (InterfaceC23149c) C23150d.f77309b.getValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: sb.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b AndroidAsync;
        public static final b Ktor;
        public static final b OkHttp;

        static {
            b bVar = new b("AndroidAsync", 0);
            AndroidAsync = bVar;
            b bVar2 = new b("OkHttp", 1);
            OkHttp = bVar2;
            b bVar3 = new b("Ktor", 2);
            Ktor = bVar3;
            b[] bVarArr = {bVar, bVar2, bVar3};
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
}
