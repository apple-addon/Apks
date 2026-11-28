package p260M7;

import android.content.Context;
import com.apple.android.music.common.actionsheet.C11722t;
import com.apple.android.music.common.actionsheet.InterfaceC11611C;
import com.apple.android.music.model.CollectionItemView;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: M7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3653b extends C11722t {

    /* JADX INFO: renamed from: f */
    public final Context f12470f;

    /* JADX INFO: renamed from: g */
    public final CollectionItemView f12471g;

    /* JADX INFO: renamed from: h */
    public final List<InterfaceC11611C> f12472h;

    public C3653b(Context context, CollectionItemView collectionItemView, List<InterfaceC11611C> list) {
        super(context, collectionItemView, list, Collections.EMPTY_LIST);
        this.f12470f = context;
        this.f12471g = collectionItemView;
        this.f12472h = list;
    }

    @Override // com.apple.android.music.common.actionsheet.C11722t, p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return m15946a(this.f12470f, this.f12472h.get(i10), this.f12471g);
    }

    @Override // com.apple.android.music.common.actionsheet.C11722t, p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f12472h.size();
    }
}
