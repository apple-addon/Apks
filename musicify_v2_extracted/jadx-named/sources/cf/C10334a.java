package cf;

import android.content.Context;
import com.apple.android.music.R;
import p900uf.AbstractC23518d;

/* JADX INFO: renamed from: cf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C10334a extends AbstractC23518d {
    public C10334a(Context context) {
        super(context);
    }

    @Override // p900uf.AbstractC23518d
    public int getItemDefaultMarginResId() {
        return R.dimen.design_bottom_navigation_margin;
    }

    @Override // p900uf.AbstractC23518d
    public int getItemLayoutResId() {
        return R.layout.design_bottom_navigation_item;
    }
}
