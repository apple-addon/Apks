package p291o1;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: renamed from: o1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5559e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f66749a = b.f66751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f66750b = c.f66752a;

    /* JADX INFO: renamed from: o1.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: o1.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements l<C5555c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f66751a = new b(1);

        @Override // p308oi.l
        public final Unit invoke(C5555c c5555c) {
            C5555c c5555c2 = c5555c;
            c5555c2.f66692M = true;
            C5583s.a(c5555c2);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: o1.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements l<C5555c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f66752a = new c(1);

        @Override // p308oi.l
        public final Unit invoke(C5555c c5555c) {
            c5555c.t2();
            return Unit.f62964a;
        }
    }

    public static final boolean a(C5555c c5555c) {
        I0 i10 = C5571k.g(c5555c).f66494i0.f66679e;
        kotlin.jvm.internal.l.e(i10, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return i10.f66528L;
    }
}
