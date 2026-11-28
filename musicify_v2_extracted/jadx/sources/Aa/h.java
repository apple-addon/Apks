package Aa;

import U.E;
import W.v0;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p252m1.A;
import p252m1.y0;
import p338q8.Na;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f392c;

    public /* synthetic */ h(Object obj, int i10, Object obj2) {
        this.f390a = i10;
        this.f391b = obj;
        this.f392c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f392c;
        Object obj3 = this.f391b;
        switch (this.f390a) {
            case 0:
                E StackedListScreen = (E) obj;
                kotlin.jvm.internal.l.g(StackedListScreen, "$this$StackedListScreen");
                com.apple.android.music.room2.b.c cVar = (com.apple.android.music.room2.b.c) obj2;
                ((PathRoomFragment) obj3).headers(StackedListScreen, cVar.f48695b, cVar.f48696c, cVar.f48697d);
                return Unit.f62964a;
            case 1:
                Context context = (Context) obj;
                kotlin.jvm.internal.l.g(context, "context");
                BlurView blurView = ((Na) androidx.databinding.g.d(LayoutInflater.from(context), R.layout.option_button_blur, null, false, androidx.databinding.g.f30585b)).f70659X;
                View decorView = ((Activity) obj3).getWindow().getDecorView();
                kotlin.jvm.internal.l.f(decorView, "getDecorView(...)");
                blurView.b((BlurTarget) obj2).c().d(decorView.getBackground());
                return blurView;
            case 2:
                A it = (A) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((InterfaceC7000t0) obj3).setValue(new U0.c(it.I(0L)));
                ((InterfaceC7000t0) obj2).setValue(new O1.l(it.a()));
                return Unit.f62964a;
            case 3:
                return new v0((L0.n) obj3, (Map) obj, (L0.l) obj2);
            case 4:
                y0.a aVar = (y0.a) obj;
                ArrayList arrayList = (ArrayList) obj3;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        Pair pair = (Pair) arrayList.get(i10);
                        y0.a.j(aVar, (y0) pair.component1(), ((O1.j) pair.component2()).f14400a);
                    }
                }
                ArrayList arrayList2 = (ArrayList) obj2;
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        Pair pair2 = (Pair) arrayList2.get(i11);
                        y0 y0Var = (y0) pair2.component1();
                        p308oi.a aVar2 = (p308oi.a) pair2.component2();
                        y0.a.j(aVar, y0Var, aVar2 != null ? ((O1.j) aVar2.invoke()).f14400a : 0L);
                    }
                }
                return Unit.f62964a;
            case 5:
                p337q7.l multiSelectMode = (p337q7.l) obj;
                kotlin.jvm.internal.l.g(multiSelectMode, "multiSelectMode");
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((InterfaceC7000t0) obj2).setValue(multiSelectMode);
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj3;
                if (multiSelectMode == p337q7.l.SELECT_ALL) {
                    playlistEditFragment.A1().selectAllForDeletion(true);
                } else if (multiSelectMode == p337q7.l.DESELECT_ALL) {
                    playlistEditFragment.A1().selectAllForDeletion(false);
                }
                return Unit.f62964a;
            case 6:
                return EmojiDao_Impl.insert$lambda$1((EmojiDao_Impl) obj3, (List) obj2, (p295o5.a) obj);
            default:
                return PlaybackStoreConfigurationImpl.populateHlsAssetUrls$lambda$0((PlaybackStoreConfigurationImpl) obj3, (p308oi.q) obj2, (BagConfig) obj);
        }
    }
}
