package ga;

import ai.C8541r;
import android.os.Bundle;
import android.util.Log;
import com.apple.android.music.model.Artwork;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.utils.C15483B0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p195J3.C2535y;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;
import p987z3.C25744w;

/* JADX INFO: renamed from: ga.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.queuefa.viewholder.SharePlayQueueItemViewHolder$bind$1", m24904f = "SharePlayQueueItemViewHolder.kt", m24905l = {71}, m24906m = "invokeSuspend")
public final class C18708o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f60251a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25744w f60252b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18709p f60253c;

    /* JADX INFO: renamed from: ga.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.queuefa.viewholder.SharePlayQueueItemViewHolder$bind$1$1", m24904f = "SharePlayQueueItemViewHolder.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<SocialProfile> f60254a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18709p f60255b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19964F<SocialProfile> c19964f, C18709p c18709p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60254a = c19964f;
            this.f60255b = c18709p;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60254a, this.f60255b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0042  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            SocialProfile socialProfile;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C19964F<SocialProfile> c19964f = this.f60254a;
            SocialProfile socialProfile2 = c19964f.f64587a;
            SocialProfile socialProfile3 = socialProfile2;
            Artwork artwork = socialProfile3 != null ? socialProfile3.artwork : null;
            C18709p c18709p = this.f60255b;
            if (artwork == null || socialProfile2.artwork.url == null) {
                socialProfile = c19964f.f64587a;
                if (socialProfile != null) {
                    c18709p.f60258v.mo28593r0(socialProfile.getSubTitle());
                }
            } else {
                String url = socialProfile2.artwork.url;
                C19981l.m26524f(url, "url");
                if (url.length() > 0) {
                    c18709p.f60258v.mo28590o0(c19964f.f64587a.artwork.url);
                } else {
                    socialProfile = c19964f.f64587a;
                    if (socialProfile != null) {
                        c18709p.f60258v.mo28593r0(socialProfile.getSubTitle());
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18708o(C25744w c25744w, C18709p c18709p, Continuation<? super C18708o> continuation) {
        super(2, continuation);
        this.f60252b = c25744w;
        this.f60253c = c18709p;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18708o(this.f60252b, this.f60253c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C18708o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [T, com.apple.android.music.model.SocialProfile] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f60251a;
        try {
            if (i10 == 0) {
                C19964F c19964fM4050a = C2535y.m4050a(obj);
                Bundle bundle = this.f60252b.f88928d.f89108J;
                String string = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_SOCIAL_PROFILE) : null;
                if (string != null) {
                    c19964fM4050a.f64587a = C15483B0.m19280k(string);
                    C7858c c7858c = C4087Y.f13770a;
                    AbstractC4538e abstractC4538e = C6890q.f23247a;
                    a aVar = new a(c19964fM4050a, this.f60253c, null);
                    this.f60251a = 1;
                    if (C4101g.m6224f(abstractC4538e, aVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        } catch (Exception e10) {
            C4060K.m6151c(Log.e(C18709p.f60256w, "bind() ERROR msg: " + e10.getMessage()));
        }
        return Unit.f64582a;
    }
}
