package p943x2;

import ai.C8541r;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p128Fj.AbstractC1462k;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: x2.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.core.view.ViewKt$allViews$1", m24904f = "View.kt", m24905l = {410, C13449BR.spotlightTitle}, m24906m = "invokeSuspend")
public final class C24868L extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super View>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84646a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f84647b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f84648c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24868L(View view, Continuation<? super C24868L> continuation) {
        super(2, continuation);
        this.f84648c = view;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C24868L c24868l = new C24868L(this.f84648c, continuation);
        c24868l.f84647b = obj;
        return c24868l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC1462k<? super View> abstractC1462k, Continuation<? super Unit> continuation) {
        return ((C24868L) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r5 == r0) goto L20;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AbstractC1462k abstractC1462k;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84646a;
        View view = this.f84648c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            abstractC1462k = (AbstractC1462k) this.f84647b;
            this.f84647b = abstractC1462k;
            this.f84646a = 1;
            if (abstractC1462k.mo2501a(view, this) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            abstractC1462k = (AbstractC1462k) this.f84647b;
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        if (view instanceof ViewGroup) {
            this.f84647b = null;
            this.f84646a = 2;
            abstractC1462k.getClass();
            Object objMo2502b = abstractC1462k.mo2502b(new C24902x(new C24866J((ViewGroup) view), C24865I.f84643a), this);
            if (objMo2502b != enumC18475a) {
                objMo2502b = Unit.f64582a;
            }
        }
        return Unit.f64582a;
    }
}
