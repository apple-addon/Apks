package p046C2;

import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p490Xd.C7813f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: C2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0484j extends AbstractC19983n implements InterfaceC21233l<C7813f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HiddenActivity f1599a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1600b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0484j(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f1599a = hiddenActivity;
        this.f1600b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C7813f c7813f) {
        HiddenActivity hiddenActivity = this.f1599a;
        C7813f c7813f2 = c7813f;
        try {
            hiddenActivity.f31000b = true;
            hiddenActivity.startIntentSenderForResult(c7813f2.f26705a.getIntentSender(), this.f1600b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f30999a;
            C19981l.m26522d(resultReceiver);
            hiddenActivity.m11668a(resultReceiver, "CREATE_UNKNOWN", "During save password, found UI intent sender failure: " + e10.getMessage());
        }
        return Unit.f64582a;
    }
}
