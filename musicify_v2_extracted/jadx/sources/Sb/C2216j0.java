package Sb;

import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.mediaservices.amskit.bindings.MediaToken;
import com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties;
import com.apple.mediaservices.amskit.mediaapi.MediaTokenService;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2216j0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20252b;

    public /* synthetic */ C2216j0(Object obj, int i10) {
        this.f20251a = i10;
        this.f20252b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f20252b;
        switch (this.f20251a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.F(((S0) obj2).c());
                return Unit.f62964a;
            case 1:
                V0.M graphicsLayer2 = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer2, "$this$graphicsLayer");
                graphicsLayer2.r(((Number) ((p308oi.a) obj2).invoke()).floatValue());
                graphicsLayer2.P(1);
                return Unit.f62964a;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((p024b0.U0) obj2).f34405q.setValue(bool);
                return Unit.f62964a;
            case 3:
                Throwable th2 = (Throwable) obj;
                String str = ShareLyricsActionSheetFragment.f40971b0;
                Objects.toString(th2);
                if (th2 != null) {
                    androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(((ShareLyricsActionSheetFragment.e) obj2).K());
                    aVar.a(R.string.share_lyrics_general_error);
                    aVar.setPositiveButton(R.string.ok, null).d();
                }
                return Unit.f62964a;
            case 4:
                return ((List) obj2).get(((Integer) obj).intValue());
            case 5:
                Integer num = (Integer) obj;
                View view = (View) obj2;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = num.intValue();
                view.setLayoutParams(marginLayoutParams);
                return Unit.f62964a;
            case 6:
                return MediaTokenService.load$lambda$0((MediaTokenRefreshProperties) obj2, (MediaToken) obj);
            case 7:
                MediaEntity currentEntity = (MediaEntity) obj;
                kotlin.jvm.internal.l.g(currentEntity, "currentEntity");
                ((R4.i) obj2).invoke(currentEntity);
                return Unit.f62964a;
            default:
                String str2 = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("DELETE FROM cached_recommendation WHERE id = ?");
                try {
                    cVarJ0.J(1, str2);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
        }
    }
}
