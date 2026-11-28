package androidx.paging;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import p334Pj.EnumC4675a;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9330m {

    /* JADX INFO: renamed from: a */
    public final b f33312a = new b(this);

    /* JADX INFO: renamed from: androidx.paging.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public AbstractC9335o0 f33313a;

        /* JADX INFO: renamed from: b */
        public final C4881o0 f33314b = C4885q0.m7125b(1, 0, EnumC4675a.DROP_OLDEST, 2);
    }

    /* JADX INFO: renamed from: androidx.paging.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: c */
        public AbstractC9335o0.a f33317c;

        /* JADX INFO: renamed from: a */
        public final a f33315a = new a();

        /* JADX INFO: renamed from: b */
        public final a f33316b = new a();

        /* JADX INFO: renamed from: d */
        public final ReentrantLock f33318d = new ReentrantLock();

        public b(C9330m c9330m) {
        }

        /* JADX INFO: renamed from: a */
        public final void m13216a(AbstractC9335o0.a aVar, InterfaceC21237p<? super a, ? super a, Unit> interfaceC21237p) {
            ReentrantLock reentrantLock = this.f33318d;
            try {
                reentrantLock.lock();
                if (aVar != null) {
                    this.f33317c = aVar;
                }
                interfaceC21237p.invoke(this.f33315a, this.f33316b);
                Unit unit = Unit.f64582a;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.paging.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33319a;

        static {
            int[] iArr = new int[EnumC6285D.values().length];
            try {
                iArr[EnumC6285D.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6285D.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33319a = iArr;
        }
    }
}
