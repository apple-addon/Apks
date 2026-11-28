package p341qc;

import Ba.C0974q;
import H0.h;
import K.Z0;
import K.f1;
import X2.r;
import Z2.AbstractC2753f0;
import Z2.C2759i0;
import Z2.k1;
import android.content.Context;
import com.apple.android.music.collection.mediaapi.fragment.C3286h0;
import kotlin.jvm.internal.l;
import p020ai.n;
import p263mc.O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC2753f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f74166c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f74167d = c.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k1.a f74168e = k1.a.f27794a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74169a;

        static {
            int[] iArr = new int[O.c.values().length];
            try {
                iArr[O.c.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O.c.SEEKABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O.c.LIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f74169a = iArr;
        }
    }

    public c() {
        super(0);
    }

    public static void h(long j10) {
        if (j10 == 4 || j10 == 2 || j10 == 512) {
            O.f65263a.getClass();
            O.j();
            return;
        }
        if (j10 == 32) {
            O.f65263a.getClass();
            int i10 = a.f74169a[O.h(O.f65278q).ordinal()];
            if (i10 == 1) {
                O.q("handleSkipNext", new C3286h0(3));
                return;
            } else if (i10 == 2) {
                O.q("handleSeekForward", new f1(5));
                return;
            } else {
                if (i10 != 3) {
                    throw new n();
                }
                return;
            }
        }
        if (j10 == 16) {
            O.f65263a.getClass();
            int i11 = a.f74169a[O.h(O.f65278q).ordinal()];
            if (i11 == 1) {
                O.q("handleSkipPrevious", new C0974q(8));
            } else if (i11 == 2) {
                O.q("handleSeekBackward", new Z0(5));
            } else if (i11 != 3) {
                throw new n();
            }
        }
    }

    @Override // Z2.AbstractC2753f0
    public final k1 c() {
        return f74168e;
    }

    @Override // Z2.AbstractC2753f0
    public final void d(Context context, r glanceId, int i10, Throwable throwable) throws Throwable {
        l.g(context, "context");
        l.g(glanceId, "glanceId");
        l.g(throwable, "throwable");
        O o10 = O.f65263a;
        String TAG = f74167d;
        l.f(TAG, "TAG");
        o10.getClass();
        O.i(TAG, throwable);
        super.d(context, glanceId, i10, throwable);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Z2.AbstractC2753f0
    public final p129fi.a e(Context context, r rVar, p150gi.c cVar) {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f74172c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f74172c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object obj = dVar.f74170a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f74172c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            h hVar = b.f74164a;
            dVar.f74172c = 1;
            if (C2759i0.a(hVar, dVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }
}
