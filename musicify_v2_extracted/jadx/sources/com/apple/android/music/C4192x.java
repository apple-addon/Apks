package com.apple.android.music;

import Qj.InterfaceC1833h;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C4153i;
import java.util.Locale;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5120i0;

/* JADX INFO: renamed from: com.apple.android.music.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$observeStoreConfigChanges$1", f = "AppleMusicApplication.kt", l = {809, 809}, m = "invokeSuspend")
public final class C4192x extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppleMusicApplication f51674b;

    /* JADX INFO: renamed from: com.apple.android.music.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AppleMusicApplication f51675a;

        /* JADX INFO: renamed from: com.apple.android.music.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.AppleMusicApplication$observeStoreConfigChanges$1$1", f = "AppleMusicApplication.kt", l = {823}, m = "emit")
        public static final class C0623a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f51676a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public BagConfig f51677b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f51678c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a<T> f51679d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f51680e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0623a(a<? super T> aVar, Continuation<? super C0623a> continuation) {
                super(continuation);
                this.f51679d = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f51678c = obj;
                this.f51680e |= Integer.MIN_VALUE;
                return this.f51679d.emit(null, this);
            }
        }

        public a(AppleMusicApplication appleMusicApplication) {
            this.f51675a = appleMusicApplication;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(BagConfig bagConfig, Continuation<? super Unit> continuation) {
            C0623a c0623a;
            com.apple.android.music.player.O oValueOf;
            if (continuation instanceof C0623a) {
                c0623a = (C0623a) continuation;
                int i10 = c0623a.f51680e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0623a.f51680e = i10 - Integer.MIN_VALUE;
                } else {
                    c0623a = new C0623a(this, continuation);
                }
            } else {
                c0623a = new C0623a(this, continuation);
            }
            Object objE = c0623a.f51678c;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0623a.f51680e;
            if (i11 == 0) {
                p020ai.r.b(objE);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Objects.toString(bagConfig);
                String explicitBadgeTreatment = bagConfig.getExplicitBadgeTreatment();
                AppleMusicApplication appleMusicApplication2 = this.f51675a;
                if (!kotlin.jvm.internal.l.c(explicitBadgeTreatment, appleMusicApplication2.f37881c)) {
                    appleMusicApplication2.f37881c = bagConfig.getExplicitBadgeTreatment();
                    AppleMusicApplication.a.a();
                    C4153i.q();
                }
                MediaPlaybackPreferences.getInstance().setEnhancedAudioEnabled(bagConfig.isEnhancedAudioEnabled());
                C5120i0 c5120i0 = C5120i0.f60834a;
                c0623a.f51676a = this;
                c0623a.f51677b = bagConfig;
                c0623a.f51680e = 1;
                objE = C5120i0.h().e(C5120i0.f60840g, Boolean.FALSE, c0623a);
                if (objE == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bagConfig = c0623a.f51677b;
                this = c0623a.f51676a;
                p020ai.r.b(objE);
            }
            if (!((Boolean) objE).booleanValue()) {
                AppleMusicApplication appleMusicApplication3 = this.f51675a;
                AppleMusicApplication appleMusicApplication4 = AppleMusicApplication.f37873Q;
                if (bagConfig != null) {
                    C5120i0.n(bagConfig.getLyricsTranslationsEnabledByDefault());
                    C5120i0.m(bagConfig.getLyricsTransliterationsEnabledByDefault());
                    try {
                        String lyricsLargerTextDefaultSetting = bagConfig.getLyricsLargerTextDefaultSetting();
                        if (lyricsLargerTextDefaultSetting == null) {
                            lyricsLargerTextDefaultSetting = "";
                        }
                        Locale locale = Locale.getDefault();
                        kotlin.jvm.internal.l.f(locale, "getDefault(...)");
                        String upperCase = lyricsLargerTextDefaultSetting.toUpperCase(locale);
                        kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                        oValueOf = com.apple.android.music.player.O.valueOf(upperCase);
                    } catch (IllegalArgumentException unused) {
                        oValueOf = com.apple.android.music.player.O.LYRICS;
                    }
                    if (oValueOf != null) {
                        C5120i0.k(oValueOf);
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4192x(AppleMusicApplication appleMusicApplication, Continuation<? super C4192x> continuation) {
        super(2, continuation);
        this.f51674b = appleMusicApplication;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4192x(this.f51674b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4192x) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (((Qj.InterfaceC1832g) r6).collect(r1, r5) == r0) goto L15;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f51673a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r6)
            goto L44
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L18:
            p020ai.r.b(r6)
            goto L32
        L1c:
            p020ai.r.b(r6)
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r6.d()
            r5.f51673a = r3
            r1 = 0
            r4 = 0
            java.lang.Object r6 = com.apple.android.music.storeapi.stores.ConfigurationStore.bagConfigFlow$default(r6, r1, r5, r3, r4)
            if (r6 != r0) goto L32
            goto L43
        L32:
            Qj.g r6 = (Qj.InterfaceC1832g) r6
            com.apple.android.music.x$a r1 = new com.apple.android.music.x$a
            com.apple.android.music.AppleMusicApplication r3 = r5.f51674b
            r1.<init>(r3)
            r5.f51673a = r2
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L44
        L43:
            return r0
        L44:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.C4192x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
