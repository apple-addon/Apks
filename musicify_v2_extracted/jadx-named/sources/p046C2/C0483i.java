package p046C2;

import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p490Xd.C7809b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: C2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0483i extends AbstractC19983n implements InterfaceC21233l<C7809b, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HiddenActivity f1597a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1598b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0483i(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f1597a = hiddenActivity;
        this.f1598b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C7809b c7809b) {
        HiddenActivity hiddenActivity = this.f1597a;
        C7809b c7809b2 = c7809b;
        try {
            hiddenActivity.f31000b = true;
            hiddenActivity.startIntentSenderForResult(c7809b2.f26694a.getIntentSender(), this.f1598b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f30999a;
            C19981l.m26522d(resultReceiver);
            hiddenActivity.m11668a(resultReceiver, "GET_UNKNOWN", "During begin sign in, one tap ui intent sender failure: " + e10.getMessage());
        }
        return Unit.f64582a;
    }
}
