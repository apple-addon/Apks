package p368Rb;

import ai.C8541r;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rb.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.UtilsKt$systemMotionEnabledFlow$1", m24904f = "Utils.kt", m24905l = {C13449BR.isTitleVisible}, m24906m = "invokeSuspend")
public final class C5052G extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f17197a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f17198b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f17199c;

    /* JADX INFO: renamed from: Rb.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends ContentObserver {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4694t<Boolean> f17200a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f17201b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4694t<? super Boolean> interfaceC4694t, Context context, Handler handler) {
            super(handler);
            this.f17200a = interfaceC4694t;
            this.f17201b = context;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            Context context = this.f17201b;
            C19981l.m26522d(context);
            this.f17200a.mo6950e(Boolean.valueOf(C5054I.m7346b(context)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5052G(Context context, Continuation<? super C5052G> continuation) {
        super(2, continuation);
        this.f17199c = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5052G c5052g = new C5052G(this.f17199c, continuation);
        c5052g.f17198b = obj;
        return c5052g;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super Boolean> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C5052G) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f17197a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.f17198b;
            Handler handler = new Handler(Looper.getMainLooper());
            Context context = this.f17199c;
            a aVar = new a(interfaceC4694t, context, handler);
            ContentResolver contentResolver = context.getContentResolver();
            contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, aVar);
            contentResolver.registerContentObserver(Settings.Global.getUriFor("window_animation_scale"), false, aVar);
            C5051F c5051f = new C5051F(contentResolver, 0, aVar);
            this.f17197a = 1;
            if (C4692r.m6982a(interfaceC4694t, c5051f, this) == enumC18475a) {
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
