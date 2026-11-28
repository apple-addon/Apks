package Ff;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import p330q.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f4404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4405c;

    public c(Context context) {
        this(context, null);
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        X xE = X.e(context, attributeSet, We.a.f25026V);
        TypedArray typedArray = xE.f68786b;
        this.f4403a = typedArray.getText(2);
        this.f4404b = xE.b(0);
        this.f4405c = typedArray.getResourceId(1, 0);
        xE.g();
    }
}
