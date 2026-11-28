package p312p1;

import android.view.MotionEvent;
import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: renamed from: p1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5672n extends n implements a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.a f67952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f67953b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5672n(MotionEvent motionEvent, androidx.compose.ui.platform.a aVar) {
        super(0);
        this.f67952a = aVar;
        this.f67953b = motionEvent;
    }

    @Override // p308oi.a
    public final Boolean invoke() {
        return Boolean.valueOf(super/*android.view.View*/.dispatchGenericMotionEvent(this.f67953b));
    }
}
