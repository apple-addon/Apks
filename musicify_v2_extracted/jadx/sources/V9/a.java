package V9;

import Z6.c;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f23522a;

    @Override // Z6.c, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return (CollectionItemView) this.f23522a.get(i10);
    }

    @Override // Z6.c, Z6.f
    public final int getItemCount() {
        return this.f23522a.size();
    }
}
