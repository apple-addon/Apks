package com.apple.android.music.player;

import ai.C8541r;
import android.os.Bundle;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p753lh.C20394f;
import p803oi.InterfaceC21237p;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: com.apple.android.music.player.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$lookupCurrentItemInLibrary$1", m24904f = "MediaPlaybackManager.kt", m24905l = {1430}, m24906m = "invokeSuspend")
public final class C13627T extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f47491a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaLibrary f47492b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3651d f47493c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C13622Q f47494d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3651d.b f47495e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Long f47496f;

    /* JADX INFO: renamed from: com.apple.android.music.player.T$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackManager$lookupCurrentItemInLibrary$1$1", m24904f = "MediaPlaybackManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13622Q f47497a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3651d.b f47498b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Long f47499c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ CollectionItemView f47500d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C13622Q c13622q, C3651d.b bVar, Long l, CollectionItemView collectionItemView, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47497a = c13622q;
            this.f47498b = bVar;
            this.f47499c = l;
            this.f47500d = collectionItemView;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f47497a, this.f47498b, this.f47499c, this.f47500d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String string;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int iM5654e = this.f47498b.m5654e();
            long jLongValue = this.f47499c.longValue();
            C13622Q c13622q = this.f47497a;
            C25744w c25744w = c13622q.f47381j;
            C25746y c25746y = c25744w != null ? c25744w.f88928d : null;
            Bundle bundle = c25746y != null ? c25746y.f89108J : null;
            if (c25744w != null && c25746y != null && bundle != null && ((C3651d.b.m5653a(iM5654e) != C3651d.b.ID_TYPE_PID || bundle.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID) == jLongValue) && (string = bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID)) != null && (C3651d.b.m5653a(iM5654e) != C3651d.b.ID_TYPE_SUBSCRIPTION_STORE_ID || Long.parseLong(string) == jLongValue))) {
                Bundle bundle2 = new Bundle(bundle);
                bundle2.putInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, 2);
                bundle2.putInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, 1);
                CollectionItemView collectionItemView = this.f47500d;
                if (collectionItemView != null) {
                    bundle2.putInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, collectionItemView.isInLibrary() ? 1 : 2);
                    bundle2.putInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, collectionItemView.getLikeState());
                }
                C25744w.b bVarM32161a = c25744w.m32161a();
                C25746y.a aVarM32171a = c25746y.m32171a();
                aVarM32171a.f89144I = bundle2;
                bVarM32161a.f88947k = new C25746y(aVarM32171a);
                c13622q.mo4085P(bVarM32161a.m32163a(), 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13627T(MediaLibrary mediaLibrary, C3651d c3651d, C13622Q c13622q, C3651d.b bVar, Long l, Continuation<? super C13627T> continuation) {
        super(2, continuation);
        this.f47492b = mediaLibrary;
        this.f47493c = c3651d;
        this.f47494d = c13622q;
        this.f47495e = bVar;
        this.f47496f = l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13627T(this.f47492b, this.f47493c, this.f47494d, this.f47495e, this.f47496f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13627T) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47491a;
        AbstractC10525l abstractC10525l = null;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC25927m<AbstractC10525l> abstractC25927mMo15074P = this.f47492b.mo15074P(this.f47493c);
                this.f47491a = 1;
                C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
                c4111l.m6245s();
                abstractC25927mMo15074P.mo32290b(new C20394f(c4111l));
                obj = c4111l.m6244r();
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            AbstractC10525l abstractC10525l2 = (AbstractC10525l) obj;
            try {
                CollectionItemView itemAtIndex = abstractC10525l2.getItemCount() > 0 ? abstractC10525l2.getItemAtIndex(0) : null;
                C13622Q c13622q = this.f47494d;
                C4101g.m6221c(c13622q.f47378g, null, null, new a(c13622q, this.f47495e, this.f47496f, itemAtIndex, null), 3);
                abstractC10525l2.release();
            } catch (Exception unused) {
                abstractC10525l = abstractC10525l2;
                if (abstractC10525l != null) {
                    abstractC10525l.release();
                }
            } catch (Throwable th3) {
                th2 = th3;
                abstractC10525l = abstractC10525l2;
                if (abstractC10525l == null) {
                    throw th2;
                }
                abstractC10525l.release();
                throw th2;
            }
        } catch (Exception unused2) {
        } catch (Throwable th4) {
            th2 = th4;
        }
        return Unit.f64582a;
    }
}
