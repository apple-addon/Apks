package com.apple.android.music;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.utils.C15564i;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p118F9.C1365k;
import p292Nj.InterfaceC4052G;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver$logAppInstallerSource$1", m24904f = "AMApplicationObserver.kt", m24905l = {385, 388}, m24906m = "invokeSuspend")
public final class C12374f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f44305a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AMApplicationObserver f44306b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12374f(AMApplicationObserver aMApplicationObserver, Continuation<? super C12374f> continuation) {
        super(2, continuation);
        this.f44306b = aMApplicationObserver;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12374f(this.f44306b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12374f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (p292Nj.C4075S.m6178b(6000, r6) == r0) goto L21;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String installingPackageName;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f44305a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19422c c19422c = C19422c.f62311a;
            this.f44305a = 1;
            c19422c.getClass();
            obj = C19422c.m25780f().m25681f(C19422c.f62315c, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        if (C0767v.m1394e().m26799k() != null) {
            Context context = this.f44306b.f38455a;
            long longVersionCode = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode();
            C15564i c15564i = C15564i.f52666a;
            C19981l.m26525g(context, "context");
            try {
                installingPackageName = context.getPackageManager().getInstallSourceInfo(context.getPackageName()).getInstallingPackageName();
            } catch (Throwable unused) {
                installingPackageName = null;
            }
            boolean z10 = AMApplicationObserver.f38454h;
            C0767v.m1394e().m26799k();
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            String strM26799k = C0767v.m1394e().m26799k();
            StringBuilder sb2 = new StringBuilder("AM: storefront: ");
            sb2.append(strM26799k);
            sb2.append(", Version: ");
            sb2.append(longVersionCode);
            firebaseCrashlytics.recordException(new Throwable(C1365k.m2299c(sb2, ", Installer: ", installingPackageName, " ")));
            C19422c.f62311a.getClass();
            C19422c.m25780f().m25683h(C19422c.f62315c, Boolean.FALSE);
        }
        return Unit.f64582a;
        if (C19981l.m26521c(obj, Boolean.FALSE)) {
            return Unit.f64582a;
        }
        if (C0767v.m1394e().m26799k() == null) {
            this.f44305a = 2;
        }
        if (C0767v.m1394e().m26799k() != null) {
            Context context2 = this.f44306b.f38455a;
            long longVersionCode2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).getLongVersionCode();
            C15564i c15564i2 = C15564i.f52666a;
            C19981l.m26525g(context2, "context");
            installingPackageName = context2.getPackageManager().getInstallSourceInfo(context2.getPackageName()).getInstallingPackageName();
            boolean z11 = AMApplicationObserver.f38454h;
            C0767v.m1394e().m26799k();
            FirebaseCrashlytics firebaseCrashlytics2 = FirebaseCrashlytics.getInstance();
            String strM26799k2 = C0767v.m1394e().m26799k();
            StringBuilder sb3 = new StringBuilder("AM: storefront: ");
            sb3.append(strM26799k2);
            sb3.append(", Version: ");
            sb3.append(longVersionCode2);
            firebaseCrashlytics2.recordException(new Throwable(C1365k.m2299c(sb3, ", Installer: ", installingPackageName, " ")));
            C19422c.f62311a.getClass();
            C19422c.m25780f().m25683h(C19422c.f62315c, Boolean.FALSE);
        }
        return Unit.f64582a;
    }
}
