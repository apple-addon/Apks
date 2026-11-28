package Ck;

import E1.C1057p;
import V0.AbstractC2555v;
import V0.C2558y;
import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import java.util.List;
import kotlin.Unit;
import p024b0.U0;
import p338q8.AbstractC5940i5;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class H implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2213b;

    public /* synthetic */ H(Object obj, int i10) {
        this.f2212a = i10;
        this.f2213b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f2213b;
        switch (this.f2212a) {
            case 0:
                InterfaceC1027l it = (InterfaceC1027l) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Boolean.valueOf(it.getIndex() != ((InterfaceC1027l) obj2).getIndex());
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                return iIntValue + "-" + ((MediaEntity) ((List) obj2).get(iIntValue)).getId();
            case 2:
                return Boolean.valueOf(((U0) obj2).f34406r.b(((C1057p) obj).f3146a));
            case 3:
                return BaseViewModel.startListeningCloudServiceEvents$lambda$0((BaseViewModel) obj2, (p452w6.c) obj);
            case 4:
                String str = (String) obj;
                ReactionsFragment reactionsFragment = (ReactionsFragment) obj2;
                reactionsFragment.e1(reactionsFragment.d1().getMostRecentReactions(1, str));
                AbstractC5940i5 abstractC5940i5 = reactionsFragment.f40628a;
                if (abstractC5940i5 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                abstractC5940i5.f72584X.setSelectedEmoji(str);
                reactionsFragment.d1().updateReaction(str);
                return Unit.f62964a;
            case 5:
                ((RecyclerView) obj2).S();
                return Unit.f62964a;
            case 6:
                Uri uri = (Uri) obj;
                kotlin.jvm.internal.l.g(uri, "uri");
                ((SocialEditProfileFragment) obj2).g1().getPickedImageUri().setValue(uri);
                return Unit.f62964a;
            default:
                X0.e Canvas = (X0.e) obj;
                kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                InterfaceC6995q0 interfaceC6995q0 = (InterfaceC6995q0) obj2;
                float f10 = 2;
                X0.e.M1(Canvas, AbstractC2555v.a.e(0.0f, 14, 0L, p042bi.o.t(new C2558y(C2558y.f23307e), new C2558y(C2558y.f23310h))), 0.0f, (((long) Float.floatToRawIntBits(interfaceC6995q0.a() / f10)) << 32) | (((long) Float.floatToRawIntBits(interfaceC6995q0.a() / f10)) & 4294967295L), X0.i.f25382a, 21, 42);
                return Unit.f62964a;
        }
    }
}
