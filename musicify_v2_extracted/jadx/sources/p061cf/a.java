package p061cf;

import android.content.Context;
import com.apple.android.music.R;
import p424uf.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends d {
    public a(Context context) {
        super(context);
    }

    @Override // p424uf.d
    public int getItemDefaultMarginResId() {
        return R.dimen.design_bottom_navigation_margin;
    }

    @Override // p424uf.d
    public int getItemLayoutResId() {
        return R.layout.design_bottom_navigation_item;
    }
}
