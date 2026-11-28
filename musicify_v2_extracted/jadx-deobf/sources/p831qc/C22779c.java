package p831qc;

import ai.C8531h;
import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import com.apple.android.music.collection.mediaapi.fragment.C10984h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p032Ba.C0331q;
import p151H0.C1852h;
import p212K.C2991Z0;
import p212K.C3009f1;
import p480X2.InterfaceC7615r;
import p520Z2.AbstractC8116f0;
import p520Z2.C8125i0;
import p520Z2.InterfaceC8132k1;

/* JADX INFO: renamed from: qc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22779c extends AbstractC8116f0 {

    /* JADX INFO: renamed from: c */
    public static final C22779c f75874c = new C22779c();

    /* JADX INFO: renamed from: d */
    public static final String f75875d = C22779c.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    public static final InterfaceC8132k1.a f75876e = InterfaceC8132k1.a.f28186a;

    /* JADX INFO: renamed from: qc.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f75877a;

        static {
            int[] iArr = new int[C20618O.c.values().length];
            try {
                iArr[C20618O.c.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C20618O.c.SEEKABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C20618O.c.LIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f75877a = iArr;
        }
    }

    public C22779c() {
        super(0);
    }

    /* JADX INFO: renamed from: h */
    public static void m29115h(long j10) {
        if (j10 == 4 || j10 == 2 || j10 == 512) {
            C20618O.f66915a.getClass();
            C20618O.m27181j();
            return;
        }
        if (j10 == 32) {
            C20618O.f66915a.getClass();
            int i10 = a.f75877a[C20618O.m27179h(C20618O.f66931q).ordinal()];
            if (i10 == 1) {
                C20618O.m27186q("handleSkipNext", new C10984h0(3));
                return;
            } else if (i10 == 2) {
                C20618O.m27186q("handleSeekForward", new C3009f1(5));
                return;
            } else {
                if (i10 != 3) {
                    throw new C8537n();
                }
                return;
            }
        }
        if (j10 == 16) {
            C20618O.f66915a.getClass();
            int i11 = a.f75877a[C20618O.m27179h(C20618O.f66931q).ordinal()];
            if (i11 == 1) {
                C20618O.m27186q("handleSkipPrevious", new C0331q(8));
            } else if (i11 == 2) {
                C20618O.m27186q("handleSeekBackward", new C2991Z0(5));
            } else if (i11 != 3) {
                throw new C8537n();
            }
        }
    }

    @Override // p520Z2.AbstractC8116f0
    /* JADX INFO: renamed from: c */
    public final InterfaceC8132k1 mo10641c() {
        return f75876e;
    }

    @Override // p520Z2.AbstractC8116f0
    /* JADX INFO: renamed from: d */
    public final void mo10642d(Context context, InterfaceC7615r glanceId, int i10, Throwable throwable) throws Throwable {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(glanceId, "glanceId");
        C19981l.m26525g(throwable, "throwable");
        C20618O c20618o = C20618O.f66915a;
        String TAG = f75875d;
        C19981l.m26524f(TAG, "TAG");
        c20618o.getClass();
        C20618O.m27180i(TAG, throwable);
        super.mo10642d(context, glanceId, i10, throwable);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p520Z2.AbstractC8116f0
    /* JADX INFO: renamed from: e */
    public final EnumC18475a mo10643e(Context context, InterfaceC7615r interfaceC7615r, AbstractC18775c abstractC18775c) {
        C22780d c22780d;
        if (abstractC18775c instanceof C22780d) {
            c22780d = (C22780d) abstractC18775c;
            int i10 = c22780d.f75880c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22780d.f75880c = i10 - Integer.MIN_VALUE;
            } else {
                c22780d = new C22780d(this, abstractC18775c);
            }
        } else {
            c22780d = new C22780d(this, abstractC18775c);
        }
        Object obj = c22780d.f75878a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22780d.f75880c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C1852h c1852h = C22778b.f75872a;
            c22780d.f75880c = 1;
            if (C8125i0.m10646a(c1852h, c22780d) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
