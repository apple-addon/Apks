package com.apple.android.music.navigation.deeplink;

import Nj.C1699g;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.common.MainActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;", "Le/i;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SdkAuthActivity extends p089e.i {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f45598W = 0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.navigation.deeplink.SdkAuthActivity$onCreate$1", f = "SdkAuthActivity.kt", l = {50}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45599a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SdkAuthActivity.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45599a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                A a10 = A.f45557a;
                this.f45599a = 1;
                obj = a10.a(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            D d10 = (D) obj;
            int i11 = SdkAuthActivity.f45598W;
            if (d10 != null) {
                new Integer(d10.f45571a);
            }
            int i12 = d10 != null ? d10.f45571a : 0;
            Intent intent = d10 != null ? d10.f45572b : null;
            SdkAuthActivity sdkAuthActivity = SdkAuthActivity.this;
            sdkAuthActivity.setResult(i12, intent);
            sdkAuthActivity.finish();
            return Unit.f62964a;
        }
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Uri data = getIntent().getData();
        if (data == null) {
            setResult(0);
            finish();
            return;
        }
        A.f45557a.getClass();
        if (A.f45560d) {
            data.toString();
            setResult(0);
            finish();
        } else {
            A.f45560d = true;
            C1699g.c(E.a.g(this), null, null, new a(null), 3);
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.setData(data);
            intent.addFlags(268435456);
            startActivity(intent);
        }
    }
}
