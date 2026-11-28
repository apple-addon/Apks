package p389Sb;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.DialogInterfaceC8598d;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.mediaservices.amskit.bindings.MediaToken;
import com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties;
import com.apple.mediaservices.amskit.mediaapi.MediaTokenService;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p361R4.C5012i;
import p438V0.InterfaceC6967M;
import p558b0.C9641U0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6074j0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20512a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20513b;

    public /* synthetic */ C6074j0(Object obj, int i10) {
        this.f20512a = i10;
        this.f20513b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f20513b;
        switch (this.f20512a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9340F(((C5948S0) obj2).m8361c());
                return Unit.f64582a;
            case 1:
                InterfaceC6967M graphicsLayer2 = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer2, "$this$graphicsLayer");
                graphicsLayer2.mo9354r(((Number) ((InterfaceC21222a) obj2).invoke()).floatValue());
                graphicsLayer2.mo9346P(1);
                return Unit.f64582a;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((C9641U0) obj2).f34933q.setValue(bool);
                return Unit.f64582a;
            case 3:
                Throwable th2 = (Throwable) obj;
                String str = ShareLyricsActionSheetFragment.f42162b0;
                Objects.toString(th2);
                if (th2 != null) {
                    DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(((ShareLyricsActionSheetFragment.C11676e) obj2).m16067K());
                    aVar.m11192a(R.string.share_lyrics_general_error);
                    aVar.setPositiveButton(R.string.ok, null).m11195d();
                }
                return Unit.f64582a;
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
                return Unit.f64582a;
            case 6:
                return MediaTokenService.load$lambda$0((MediaTokenRefreshProperties) obj2, (MediaToken) obj);
            case 7:
                MediaEntity currentEntity = (MediaEntity) obj;
                C19981l.m26525g(currentEntity, "currentEntity");
                ((C5012i) obj2).invoke(currentEntity);
                return Unit.f64582a;
            default:
                String str2 = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("DELETE FROM cached_recommendation WHERE id = ?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str2);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
        }
    }
}
