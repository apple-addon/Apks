package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.f1;
import java.text.NumberFormat;
import java.util.Locale;
import p338q8.I8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class IndexDancingBarView extends N {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f42348c;

    public IndexDancingBarView(Context context) {
        this(context, null, 0);
    }

    @Override // com.apple.android.music.common.views.N
    public final void a() {
        f1.m(this.f42406a);
        f1.n(this.f42348c);
    }

    @Override // com.apple.android.music.common.views.N
    public final void b() {
        f1.n(this.f42406a);
        f1.m(this.f42348c);
    }

    public TextView getIndexView() {
        return this.f42348c;
    }

    @Override // com.apple.android.music.common.views.N
    public int getLayoutResource() {
        return R.layout.view_holder_index_dancing_bar_view;
    }

    public void setContentItem(CollectionItemView collectionItemView) {
        int i10 = I8.f70159b;
        setIndex(Integer.toString(collectionItemView == null ? 0 : collectionItemView.getPosition()));
        String id2 = collectionItemView.getId();
        collectionItemView.getPersistentId();
        this.f42407b = id2;
        p338q8.G0.t(this.f42348c, collectionItemView);
    }

    public void setDancingBarColor(int i10) {
        this.f42406a.setBarColor(i10);
    }

    public void setIndex(String str) {
        if (str != null) {
            this.f42348c.setText(NumberFormat.getInstance(Locale.getDefault()).format(str));
        }
    }

    public IndexDancingBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IndexDancingBarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42348c = (TextView) findViewById(R.id.list_item_track_index);
    }
}
