package U5;

import android.content.Context;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.R;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22103c;

    public /* synthetic */ L(Object obj, int i10, Object obj2) {
        this.f22101a = i10;
        this.f22102b = obj;
        this.f22103c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        String string;
        switch (this.f22101a) {
            case 0:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((S) this.f22102b).f22117c.handle(_connection, (z) this.f22103c);
                return Unit.f62964a;
            case 1:
                return PlayerLyricsViewModel.translationOrPronunciationSelectedLiveResult$lambda$4$lambda$3((MediatorLiveData) this.f22102b, (PlayerLyricsViewModel) this.f22103c, (Boolean) obj);
            case 2:
                U.E LazyColumn = (U.E) obj;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                p308oi.l lVar = (p308oi.l) this.f22102b;
                if (lVar != null) {
                    lVar.invoke(LazyColumn);
                }
                ((p308oi.l) this.f22103c).invoke(LazyColumn);
                return Unit.f62964a;
            case 3:
                String str = (String) this.f22102b;
                String str2 = (String) this.f22103c;
                p295o5.a _connection2 = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection2, "_connection");
                p295o5.c cVarJ0 = _connection2.J0("DELETE FROM cached_recommendation WHERE parentId = ? AND type = ?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.J(2, str2);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            default:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                boolean z10 = ((kotlin.jvm.internal.B) this.f22102b).f62965a;
                Context context = (Context) this.f22103c;
                if (z10) {
                    string = context.getString(R.string.selected);
                    kotlin.jvm.internal.l.d(string);
                } else {
                    string = context.getString(R.string.unselected);
                    kotlin.jvm.internal.l.d(string);
                }
                p447w1.H.p(string, semantics);
                return Unit.f62964a;
        }
    }
}
