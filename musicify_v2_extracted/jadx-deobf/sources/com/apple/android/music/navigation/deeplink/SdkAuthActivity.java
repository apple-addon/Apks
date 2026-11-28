package com.apple.android.music.navigation.deeplink;

import ai.C8541r;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.common.MainActivity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p087E.C0911a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p609e.ActivityC18198i;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;", "Le/i;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SdkAuthActivity extends ActivityC18198i {

    /* JADX INFO: renamed from: W */
    public static final /* synthetic */ int f46846W = 0;

    /* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.SdkAuthActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.SdkAuthActivity$onCreate$1", m24904f = "SdkAuthActivity.kt", m24905l = {50}, m24906m = "invokeSuspend")
    public static final class C13392a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46847a;

        public C13392a(Continuation<? super C13392a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SdkAuthActivity.this.new C13392a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13392a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46847a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C13383A c13383a = C13383A.f46805a;
                this.f46847a = 1;
                obj = c13383a.m16983a(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C13386D c13386d = (C13386D) obj;
            int i11 = SdkAuthActivity.f46846W;
            if (c13386d != null) {
                new Integer(c13386d.f46819a);
            }
            int i12 = c13386d != null ? c13386d.f46819a : 0;
            Intent intent = c13386d != null ? c13386d.f46820b : null;
            SdkAuthActivity sdkAuthActivity = SdkAuthActivity.this;
            sdkAuthActivity.setResult(i12, intent);
            sdkAuthActivity.finish();
            return Unit.f64582a;
        }
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Uri data = getIntent().getData();
        if (data == null) {
            setResult(0);
            finish();
            return;
        }
        C13383A.f46805a.getClass();
        if (C13383A.f46808d) {
            data.toString();
            setResult(0);
            finish();
        } else {
            C13383A.f46808d = true;
            C4101g.m6221c(C0911a.m1575g(this), null, null, new C13392a(null), 3);
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.setData(data);
            intent.addFlags(268435456);
            startActivity(intent);
        }
    }
}
