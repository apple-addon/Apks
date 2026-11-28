package bh;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p215K2.InterfaceC3125i;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p296O2.C4315j;
import p355Qj.InterfaceC4864g;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: bh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10046h {

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<Boolean> f36752c = C4313h.m6542a("firebase_sessions_enabled");

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Double> f36753d = new AbstractC4310e.a<>("firebase_sessions_sampling_rate");

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Integer> f36754e = C4313h.m6543b("firebase_sessions_restart_timeout");

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<Integer> f36755f = C4313h.m6543b("firebase_sessions_cache_duration");

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<Long> f36756g = C4313h.m6544c("firebase_sessions_cache_updated_time");

    /* JADX INFO: renamed from: a */
    public final InterfaceC3125i<AbstractC4310e> f36757a;

    /* JADX INFO: renamed from: b */
    public C10043e f36758b;

    /* JADX INFO: renamed from: bh.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.google.firebase.sessions.settings.SettingsCache$1", m24904f = "SettingsCache.kt", m24905l = {46}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C10046h f36759a;

        /* JADX INFO: renamed from: b */
        public int f36760b;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C10046h.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C10046h c10046h;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f36760b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C10046h c10046h2 = C10046h.this;
                InterfaceC4864g<AbstractC4310e> data = c10046h2.f36757a.getData();
                this.f36759a = c10046h2;
                this.f36760b = 1;
                Object objM16692v = C12947Q0.m16692v(data, this);
                if (objM16692v == enumC18475a) {
                    return enumC18475a;
                }
                obj = objM16692v;
                c10046h = c10046h2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c10046h = this.f36759a;
                C8541r.m11034b(obj);
            }
            C10046h.m14312a(c10046h, ((AbstractC4310e) obj).m6540e());
            return Unit.f64582a;
        }
    }

    public C10046h(InterfaceC3125i<AbstractC4310e> interfaceC3125i) throws Throwable {
        this.f36757a = interfaceC3125i;
        C4101g.m6222d(C18311f.f58862a, new a(null));
    }

    /* JADX INFO: renamed from: a */
    public static final void m14312a(C10046h c10046h, AbstractC4310e abstractC4310e) {
        c10046h.getClass();
        c10046h.f36758b = new C10043e((Boolean) abstractC4310e.mo6534c(f36752c), (Double) abstractC4310e.mo6534c(f36753d), (Integer) abstractC4310e.mo6534c(f36754e), (Integer) abstractC4310e.mo6534c(f36755f), (Long) abstractC4310e.mo6534c(f36756g));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14313b() {
        Integer num;
        C10043e c10043e = this.f36758b;
        if (c10043e == null) {
            C19981l.m26531m("sessionConfigs");
            throw null;
        }
        if (c10043e != null) {
            Long l = c10043e.f36741e;
            return l == null || (num = c10043e.f36740d) == null || (System.currentTimeMillis() - l.longValue()) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) >= ((long) num.intValue());
        }
        C19981l.m26531m("sessionConfigs");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m14314c(AbstractC4310e.a aVar, Object obj, AbstractC18775c abstractC18775c) {
        C10047i c10047i;
        if (abstractC18775c instanceof C10047i) {
            c10047i = (C10047i) abstractC18775c;
            int i10 = c10047i.f36764c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10047i.f36764c = i10 - Integer.MIN_VALUE;
            } else {
                c10047i = new C10047i(this, abstractC18775c);
            }
        } else {
            c10047i = new C10047i(this, abstractC18775c);
        }
        Object obj2 = c10047i.f36762a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c10047i.f36764c;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                InterfaceC3125i<AbstractC4310e> interfaceC3125i = this.f36757a;
                C10048j c10048j = new C10048j(obj, aVar, this, null);
                c10047i.f36764c = 1;
                if (C4315j.m6551f(interfaceC3125i, c10048j, c10047i) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj2);
            }
        } catch (IOException e10) {
            e10.toString();
        }
        return Unit.f64582a;
    }
}
