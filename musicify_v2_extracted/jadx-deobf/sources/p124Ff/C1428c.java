package p124Ff;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import p472We.C7477a;
import p821q.C21695X;

/* JADX INFO: renamed from: Ff.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1428c extends View {

    /* JADX INFO: renamed from: a */
    public final CharSequence f4423a;

    /* JADX INFO: renamed from: b */
    public final Drawable f4424b;

    /* JADX INFO: renamed from: c */
    public final int f4425c;

    public C1428c(Context context) {
        this(context, null);
    }

    public C1428c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C21695X c21695xM28379e = C21695X.m28379e(context, attributeSet, C7477a.f25361V);
        TypedArray typedArray = c21695xM28379e.f70481b;
        this.f4423a = typedArray.getText(2);
        this.f4424b = c21695xM28379e.m28382b(0);
        this.f4425c = typedArray.getResourceId(1, 0);
        c21695xM28379e.m28385g();
    }
}
