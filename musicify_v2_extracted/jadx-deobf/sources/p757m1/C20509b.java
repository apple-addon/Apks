package p757m1;

import kotlin.jvm.internal.C19980k;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;

/* JADX INFO: renamed from: m1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20509b {

    /* JADX INFO: renamed from: a */
    public static final C20535o f66602a = new C20535o(a.f66604a);

    /* JADX INFO: renamed from: b */
    public static final C20535o f66603b = new C20535o(b.f66605a);

    /* JADX INFO: renamed from: m1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C19980k implements InterfaceC21237p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a */
        public static final a f66604a = new a(2, C22829a.class, "min", "min(II)I", 1);

        @Override // p803oi.InterfaceC21237p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.min(num.intValue(), num2.intValue()));
        }
    }

    /* JADX INFO: renamed from: m1.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends C19980k implements InterfaceC21237p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a */
        public static final b f66605a = new b(2, C22829a.class, "max", "max(II)I", 1);

        @Override // p803oi.InterfaceC21237p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.max(num.intValue(), num2.intValue()));
        }
    }
}
