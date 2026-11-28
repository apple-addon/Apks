package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15557f1;
import java.text.NumberFormat;
import java.util.Locale;
import p829q8.C21972G0;
import p829q8.C22014I8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class IndexDancingBarView extends AbstractC12096N {

    /* JADX INFO: renamed from: c */
    public final TextView f43546c;

    public IndexDancingBarView(Context context) {
        this(context, null, 0);
    }

    @Override // com.apple.android.music.common.views.AbstractC12096N
    /* JADX INFO: renamed from: a */
    public final void mo16114a() {
        C15557f1.m19409m(this.f43606a);
        C15557f1.m19410n(this.f43546c);
    }

    @Override // com.apple.android.music.common.views.AbstractC12096N
    /* JADX INFO: renamed from: b */
    public final void mo16115b() {
        C15557f1.m19410n(this.f43606a);
        C15557f1.m19409m(this.f43546c);
    }

    public TextView getIndexView() {
        return this.f43546c;
    }

    @Override // com.apple.android.music.common.views.AbstractC12096N
    public int getLayoutResource() {
        return R.layout.view_holder_index_dancing_bar_view;
    }

    public void setContentItem(CollectionItemView collectionItemView) {
        int i10 = C22014I8.f71867b;
        setIndex(Integer.toString(collectionItemView == null ? 0 : collectionItemView.getPosition()));
        String id2 = collectionItemView.getId();
        collectionItemView.getPersistentId();
        this.f43607b = id2;
        C21972G0.m28629t(this.f43546c, collectionItemView);
    }

    public void setDancingBarColor(int i10) {
        this.f43606a.setBarColor(i10);
    }

    public void setIndex(String str) {
        if (str != null) {
            this.f43546c.setText(NumberFormat.getInstance(Locale.getDefault()).format(str));
        }
    }

    public IndexDancingBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IndexDancingBarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43546c = (TextView) findViewById(R.id.list_item_track_index);
    }
}
