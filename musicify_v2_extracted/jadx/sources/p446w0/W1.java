package p446w0;

import L0.m;
import kotlin.jvm.internal.C5267k;
import p020ai.l;
import p252m1.C5461o;
import p252m1.Q0;
import p308oi.p;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5461o f78708a = new C5461o(b.f78712a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Q0 f78709b = new Q0(a.f78711a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E1 f78710c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f78711a = new a(2, p347qi.a.class, "min", "min(II)I", 1);

        @Override // p308oi.p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.min(num.intValue(), num2.intValue()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f78712a = new b(2, p347qi.a.class, "min", "min(II)I", 1);

        @Override // p308oi.p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.min(num.intValue(), num2.intValue()));
        }
    }

    static {
        l.b(new m(8));
        f78710c = new E1(new L0.p(6));
    }
}
