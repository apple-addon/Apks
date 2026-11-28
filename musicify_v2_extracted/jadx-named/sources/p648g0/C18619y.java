package p648g0;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import java.util.Objects;
import kotlin.Unit;
import p073D7.C0802h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p970y7.InterfaceC25297H;

/* JADX INFO: renamed from: g0.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18619y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f60000a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f60001b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f60002c;

    public /* synthetic */ C18619y(Object obj, int i10, Object obj2) {
        this.f60000a = i10;
        this.f60001b = obj;
        this.f60002c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws PendingIntent.CanceledException {
        switch (this.f60000a) {
            case 0:
                TextClassification textClassification = (TextClassification) this.f60002c;
                String text = textClassification.getText();
                PendingIntent activity = PendingIntent.getActivity((Context) this.f60001b, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        activity.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
                    } catch (PendingIntent.CanceledException e10) {
                        Objects.toString(activity);
                        e10.toString();
                    }
                } else {
                    activity.send();
                }
                break;
            default:
                ((InterfaceC21233l) this.f60001b).invoke(new InterfaceC25297H.e(((C0802h) this.f60002c).f2693a));
                break;
        }
        return Unit.f64582a;
    }
}
