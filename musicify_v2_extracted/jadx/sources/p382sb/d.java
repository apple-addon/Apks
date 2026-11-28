package p382sb;

import com.google.android.gms.internal.measurement.C4609h0;
import p020ai.l;
import p020ai.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f75574a = b.OkHttp;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f75575b = l.b(new R4.b(4));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static c a() {
            return (c) d.f75575b.getValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
}
