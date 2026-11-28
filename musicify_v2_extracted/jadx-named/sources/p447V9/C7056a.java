package p447V9;

import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import p524Z6.C8236c;

/* JADX INFO: renamed from: V9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7056a extends C8236c {

    /* JADX INFO: renamed from: a */
    public ArrayList f23826a;

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return (CollectionItemView) this.f23826a.get(i10);
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f23826a.size();
    }
}
