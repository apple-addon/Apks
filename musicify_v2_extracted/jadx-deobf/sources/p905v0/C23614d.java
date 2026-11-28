package p905v0;

import android.content.Context;
import android.view.ViewGroup;
import com.apple.android.music.R;
import ee.C18287h;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: renamed from: v0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lv0/d;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "material-ripple"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C23614d extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final int f78860a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f78861b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f78862c;

    /* JADX INFO: renamed from: d */
    public final C18287h f78863d;

    /* JADX INFO: renamed from: e */
    public int f78864e;

    public C23614d(Context context) {
        super(context);
        this.f78860a = 5;
        ArrayList arrayList = new ArrayList();
        this.f78861b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f78862c = arrayList2;
        this.f78863d = new C18287h();
        setClipChildren(false);
        C23616f c23616f = new C23616f(context);
        addView(c23616f);
        arrayList.add(c23616f);
        arrayList2.add(c23616f);
        this.f78864e = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
