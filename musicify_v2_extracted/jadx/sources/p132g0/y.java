package p132g0;

import D7.h;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import java.util.Objects;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p493y7.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f58450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f58451c;

    public /* synthetic */ y(Object obj, int i10, Object obj2) {
        this.f58449a = i10;
        this.f58450b = obj;
        this.f58451c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() throws PendingIntent.CanceledException {
        switch (this.f58449a) {
            case 0:
                TextClassification textClassification = (TextClassification) this.f58451c;
                String text = textClassification.getText();
                PendingIntent activity = PendingIntent.getActivity((Context) this.f58450b, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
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
                ((l) this.f58450b).invoke(new H.e(((h) this.f58451c).f2691a));
                break;
        }
        return Unit.f62964a;
    }
}
