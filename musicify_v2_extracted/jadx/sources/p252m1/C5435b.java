package p252m1;

import kotlin.jvm.internal.C5267k;
import p308oi.p;

/* JADX INFO: renamed from: m1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5435b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5461o f64951a = new C5461o(a.f64953a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C5461o f64952b = new C5461o(C0768b.f64954a);

    /* JADX INFO: renamed from: m1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C5267k implements p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f64953a = new a(2, p347qi.a.class, "min", "min(II)I", 1);

        @Override // p308oi.p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.min(num.intValue(), num2.intValue()));
        }
    }

    /* JADX INFO: renamed from: m1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class C0768b extends C5267k implements p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0768b f64954a = new C0768b(2, p347qi.a.class, "max", "max(II)I", 1);

        @Override // p308oi.p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.max(num.intValue(), num2.intValue()));
        }
    }
}
