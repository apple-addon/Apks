package p920w0;

import ai.C8535l;
import kotlin.jvm.internal.C19980k;
import p234L0.C3420m;
import p234L0.C3423p;
import p757m1.C20491Q0;
import p757m1.C20535o;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p984z0.C25519E1;

/* JADX INFO: renamed from: w0.W1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24019W1 {

    /* JADX INFO: renamed from: a */
    public static final C20535o f80494a = new C20535o(b.f80498a);

    /* JADX INFO: renamed from: b */
    public static final C20491Q0 f80495b = new C20491Q0(a.f80497a);

    /* JADX INFO: renamed from: c */
    public static final C25519E1 f80496c;

    /* JADX INFO: renamed from: w0.W1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21237p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a */
        public static final a f80497a = new a(2, C22829a.class, "min", "min(II)I", 1);

        @Override // p803oi.InterfaceC21237p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.min(num.intValue(), num2.intValue()));
        }
    }

    /* JADX INFO: renamed from: w0.W1$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C19980k implements InterfaceC21237p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a */
        public static final b f80498a = new b(2, C22829a.class, "min", "min(II)I", 1);

        @Override // p803oi.InterfaceC21237p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.min(num.intValue(), num2.intValue()));
        }
    }

    static {
        C8535l.m11031b(new C3420m(8));
        f80496c = new C25519E1(new C3423p(6));
    }
}
