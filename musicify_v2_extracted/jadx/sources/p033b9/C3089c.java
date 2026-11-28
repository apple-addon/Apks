package p033b9;

import D0.g;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import java.util.HashMap;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;

/* JADX INFO: renamed from: b9.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3089c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f35485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f35486c;

    public /* synthetic */ C3089c(int i10, l lVar, boolean z10) {
        this.f35484a = i10;
        this.f35486c = lVar;
        this.f35485b = z10;
    }

    @Override // p308oi.a
    public final Object invoke() throws Exception {
        l lVar = this.f35486c;
        boolean z10 = this.f35485b;
        switch (this.f35484a) {
            case 0:
                int i10 = ChildAccountCreationAskToBuyFragment.f43313f;
                ((g) lVar).invoke(Boolean.valueOf(z10));
                break;
            default:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                lVar.invoke(Boolean.valueOf(z10));
                break;
        }
        return Unit.f62964a;
    }
}
