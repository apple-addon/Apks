package com.apple.android.music;

import ai.C8541r;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.EnumC13614O;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Locale;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4866h;
import p712ja.C19441i0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication$observeStoreConfigChanges$1", m24904f = "AppleMusicApplication.kt", m24905l = {809, 809}, m24906m = "invokeSuspend")
public final class C15654x extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f53061a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppleMusicApplication f53062b;

    /* JADX INFO: renamed from: com.apple.android.music.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AppleMusicApplication f53063a;

        /* JADX INFO: renamed from: com.apple.android.music.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication$observeStoreConfigChanges$1$1", m24904f = "AppleMusicApplication.kt", m24905l = {823}, m24906m = "emit")
        public static final class C26197a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public a f53064a;

            /* JADX INFO: renamed from: b */
            public BagConfig f53065b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f53066c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a<T> f53067d;

            /* JADX INFO: renamed from: e */
            public int f53068e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26197a(a<? super T> aVar, Continuation<? super C26197a> continuation) {
                super(continuation);
                this.f53067d = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f53066c = obj;
                this.f53068e |= Integer.MIN_VALUE;
                return this.f53067d.emit(null, this);
            }
        }

        public a(AppleMusicApplication appleMusicApplication) {
            this.f53063a = appleMusicApplication;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(BagConfig bagConfig, Continuation<? super Unit> continuation) {
            C26197a c26197a;
            EnumC13614O enumC13614OValueOf;
            if (continuation instanceof C26197a) {
                c26197a = (C26197a) continuation;
                int i10 = c26197a.f53068e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26197a.f53068e = i10 - Integer.MIN_VALUE;
                } else {
                    c26197a = new C26197a(this, continuation);
                }
            } else {
                c26197a = new C26197a(this, continuation);
            }
            Object objM25680e = c26197a.f53066c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26197a.f53068e;
            if (i11 == 0) {
                C8541r.m11034b(objM25680e);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Objects.toString(bagConfig);
                String explicitBadgeTreatment = bagConfig.getExplicitBadgeTreatment();
                AppleMusicApplication appleMusicApplication2 = this.f53063a;
                if (!C19981l.m26521c(explicitBadgeTreatment, appleMusicApplication2.f38478c)) {
                    appleMusicApplication2.f38478c = bagConfig.getExplicitBadgeTreatment();
                    AppleMusicApplication.C10541a.m15193a();
                    C15564i.m19434q();
                }
                MediaPlaybackPreferences.getInstance().setEnhancedAudioEnabled(bagConfig.isEnhancedAudioEnabled());
                C19441i0 c19441i0 = C19441i0.f62417a;
                c26197a.f53064a = this;
                c26197a.f53065b = bagConfig;
                c26197a.f53068e = 1;
                objM25680e = C19441i0.m25796h().m25680e(C19441i0.f62423g, Boolean.FALSE, c26197a);
                if (objM25680e == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bagConfig = c26197a.f53065b;
                this = c26197a.f53064a;
                C8541r.m11034b(objM25680e);
            }
            if (!((Boolean) objM25680e).booleanValue()) {
                AppleMusicApplication appleMusicApplication3 = this.f53063a;
                AppleMusicApplication appleMusicApplication4 = AppleMusicApplication.f38470Q;
                if (bagConfig != null) {
                    C19441i0.m25802n(bagConfig.getLyricsTranslationsEnabledByDefault());
                    C19441i0.m25801m(bagConfig.getLyricsTransliterationsEnabledByDefault());
                    try {
                        String lyricsLargerTextDefaultSetting = bagConfig.getLyricsLargerTextDefaultSetting();
                        if (lyricsLargerTextDefaultSetting == null) {
                            lyricsLargerTextDefaultSetting = "";
                        }
                        Locale locale = Locale.getDefault();
                        C19981l.m26524f(locale, "getDefault(...)");
                        String upperCase = lyricsLargerTextDefaultSetting.toUpperCase(locale);
                        C19981l.m26524f(upperCase, "toUpperCase(...)");
                        enumC13614OValueOf = EnumC13614O.valueOf(upperCase);
                    } catch (IllegalArgumentException unused) {
                        enumC13614OValueOf = EnumC13614O.LYRICS;
                    }
                    if (enumC13614OValueOf != null) {
                        C19441i0.m25799k(enumC13614OValueOf);
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15654x(AppleMusicApplication appleMusicApplication, Continuation<? super C15654x> continuation) {
        super(2, continuation);
        this.f53062b = appleMusicApplication;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15654x(this.f53062b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15654x) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (((p355Qj.InterfaceC4864g) r6).collect(r1, r5) == r0) goto L15;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f53061a;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
        this.f53061a = 1;
        obj = ConfigurationStore.bagConfigFlow$default(configurationStoreM26792d, false, this, 1, null);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        a aVar = new a(this.f53062b);
        this.f53061a = 2;
    }
}
