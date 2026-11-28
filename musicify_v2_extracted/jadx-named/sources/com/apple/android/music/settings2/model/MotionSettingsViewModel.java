package com.apple.android.music.settings2.model;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p388Sa.C5777N;
import p712ja.C19374E0;
import p712ja.C19465u0;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/MotionSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "()Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MotionSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final InterfaceC4871j0<AbstractC4310e> _preferencesStateFlow;
    private final InterfaceC4899x0<AbstractC4310e> preferencesStateFlow;
    private final C19374E0 settingsManager;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.MotionSettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.MotionSettingsViewModel$1", m24904f = "MotionSettingsViewModel.kt", m24905l = {25}, m24906m = "invokeSuspend")
    public static final class C15047a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51156a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.MotionSettingsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MotionSettingsViewModel f51158a;

            public a(MotionSettingsViewModel motionSettingsViewModel) {
                this.f51158a = motionSettingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f51158a._preferencesStateFlow.emit((AbstractC4310e) obj, continuation);
                return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
            }
        }

        public C15047a(Continuation<? super C15047a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionSettingsViewModel.this.new C15047a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15047a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51156a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MotionSettingsViewModel motionSettingsViewModel = MotionSettingsViewModel.this;
                InterfaceC4864g<AbstractC4310e> data = motionSettingsViewModel.getSettingsManager().f61991a.getData();
                a aVar = new a(motionSettingsViewModel);
                this.f51156a = 1;
                if (data.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotionSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._preferencesStateFlow = c4901y0M7132a;
        this.preferencesStateFlow = C12947Q0.m16676f(c4901y0M7132a);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15047a(null), 3);
    }

    public final List<AbstractC15100b> getPreferenceItems() {
        String string = getApplication().getApplicationContext().getString(R.string.disable_motion_setting);
        C19981l.m26524f(string, "getString(...)");
        String string2 = getApplication().getApplicationContext().getString(R.string.disable_motion_setting_message);
        C19465u0.f62547a.getClass();
        AbstractC15100b.b.i iVar = new AbstractC15100b.b.i(new C5777N(C19465u0.f62552f, Boolean.TRUE), string, string2, null, 24);
        String string3 = getApplication().getApplicationContext().getString(R.string.reduce_player_motion_setting);
        C19981l.m26524f(string3, "getString(...)");
        return C0354c.m568l(new AbstractC15100b.a(null, C10076o.m14390t(iVar, new AbstractC15100b.b.i(new C5777N(C19465u0.f62553g, Boolean.FALSE), string3, getApplication().getApplicationContext().getString(R.string.reduce_player_motion_setting_message), null, 24)), null, 59));
    }

    public final InterfaceC4899x0<AbstractC4310e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }
}
