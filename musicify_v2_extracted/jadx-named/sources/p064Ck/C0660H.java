package p064Ck;

import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10076o;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0981p;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p478X0.C7572i;
import p478X0.InterfaceC7568e;
import p558b0.C9641U0;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22460i5;
import p926w6.C24320c;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: Ck.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0660H implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2210a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2211b;

    public /* synthetic */ C0660H(Object obj, int i10) {
        this.f2210a = i10;
        this.f2211b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f2211b;
        switch (this.f2210a) {
            case 0:
                InterfaceC0700l it = (InterfaceC0700l) obj;
                C19981l.m26525g(it, "it");
                return Boolean.valueOf(it.getIndex() != ((InterfaceC0700l) obj2).getIndex());
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                return iIntValue + "-" + ((MediaEntity) ((List) obj2).get(iIntValue)).getId();
            case 2:
                return Boolean.valueOf(((C9641U0) obj2).f34934r.m13989b(((C0981p) obj).f3151a));
            case 3:
                return BaseViewModel.startListeningCloudServiceEvents$lambda$0((BaseViewModel) obj2, (C24320c) obj);
            case 4:
                String str = (String) obj;
                ReactionsFragment reactionsFragment = (ReactionsFragment) obj2;
                reactionsFragment.m15854e1(reactionsFragment.m15853d1().getMostRecentReactions(1, str));
                AbstractC22460i5 abstractC22460i5 = reactionsFragment.f41815a;
                if (abstractC22460i5 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                abstractC22460i5.f74292X.setSelectedEmoji(str);
                reactionsFragment.m15853d1().updateReaction(str);
                return Unit.f64582a;
            case 5:
                ((RecyclerView) obj2).m13457S();
                return Unit.f64582a;
            case 6:
                Uri uri = (Uri) obj;
                C19981l.m26525g(uri, "uri");
                ((SocialEditProfileFragment) obj2).m19136g1().getPickedImageUri().setValue(uri);
                return Unit.f64582a;
            default:
                InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                C19981l.m26525g(Canvas, "$this$Canvas");
                InterfaceC25614q0 interfaceC25614q0 = (InterfaceC25614q0) obj2;
                float f10 = 2;
                InterfaceC7568e.m10038M1(Canvas, AbstractC7014v.a.m9462e(0.0f, 14, 0L, C10076o.m14390t(new C7017y(C7017y.f23608e), new C7017y(C7017y.f23611h))), 0.0f, (((long) Float.floatToRawIntBits(interfaceC25614q0.mo31756a() / f10)) << 32) | (((long) Float.floatToRawIntBits(interfaceC25614q0.mo31756a() / f10)) & 4294967295L), C7572i.f25725a, 21, 42);
                return Unit.f64582a;
        }
    }
}
