package p428v0;

import android.content.Context;
import android.view.ViewGroup;
import com.apple.android.music.R;
import java.util.ArrayList;
import kotlin.Metadata;
import p104ee.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lv0/d;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f77104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f77105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f77106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f77107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f77108e;

    public d(Context context) {
        super(context);
        this.f77104a = 5;
        ArrayList arrayList = new ArrayList();
        this.f77105b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f77106c = arrayList2;
        this.f77107d = new h();
        setClipChildren(false);
        f fVar = new f(context);
        addView(fVar);
        arrayList.add(fVar);
        arrayList2.add(fVar);
        this.f77108e = 1;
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
