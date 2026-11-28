package androidx.paging;

import Qj.q0;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: renamed from: androidx.paging.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2940m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f32813a = new b(this);

    /* JADX INFO: renamed from: androidx.paging.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o0 f32814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Qj.o0 f32815b = q0.b(1, 0, Pj.a.DROP_OLDEST, 2);
    }

    /* JADX INFO: renamed from: androidx.paging.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public o0.a f32818c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f32816a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f32817b = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ReentrantLock f32819d = new ReentrantLock();

        public b(C2940m c2940m) {
        }

        public final void a(o0.a aVar, p308oi.p<? super a, ? super a, Unit> pVar) {
            ReentrantLock reentrantLock = this.f32819d;
            try {
                reentrantLock.lock();
                if (aVar != null) {
                    this.f32818c = aVar;
                }
                pVar.invoke(this.f32816a, this.f32817b);
                Unit unit = Unit.f62964a;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.paging.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32820a;

        static {
            int[] iArr = new int[T4.D.values().length];
            try {
                iArr[T4.D.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.D.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32820a = iArr;
        }
    }
}
