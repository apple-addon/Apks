package com.apple.android.music.concerts;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10086y;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p064Ck.C0658F;
import p151H0.C1853i;
import p368Rb.C5068n;
import p418U.InterfaceC6518d;
import p437V.InterfaceC6950v;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
import p710j8.C19345h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/concerts/ConcertHubRoomFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/concerts/x;", "uiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConcertHubRoomFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f44008e = 0;

    /* JADX INFO: renamed from: a */
    public String f44009a;

    /* JADX INFO: renamed from: b */
    public Object f44010b = C10086y.f36820a;

    /* JADX INFO: renamed from: c */
    public final C9163d0 f44011c;

    /* JADX INFO: renamed from: d */
    public final C19345h f44012d;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12227a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C12227a() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                ConcertHubRoomFragment concertHubRoomFragment = ConcertHubRoomFragment.this;
                concertHubRoomFragment.m16220t1((InterfaceC12277x) C21844b.m28510c(((ConcertHubRoomViewModel) concertHubRoomFragment.f44011c.getValue()).getShelvesUiStateFlow(), interfaceC25604n2).getValue(), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12228b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f44014a;

        public C12228b(String str) {
            this.f44014a = str;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C.f970a.m530d(this.f44014a, 0, interfaceC25604n2, C13449BR.showDescription, 2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12229c implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f44015a;

        public C12229c(String str) {
            this.f44015a = str;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6950v item = interfaceC6950v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C.f970a.m530d(this.f44015a, 0, interfaceC25604n2, C13449BR.showDescription, 2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12230d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12230d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ConcertHubRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12231e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12230d f44017a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12231e(C12230d c12230d) {
            super(0);
            this.f44017a = c12230d;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f44017a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12232f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44018a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12232f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44018a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f44018a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12233g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44019a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12233g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44019a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44019a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public ConcertHubRoomFragment() {
        C0658F c0658f = new C0658F(this, 5);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12231e(new C12230d()));
        this.f44011c = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ConcertHubRoomViewModel.class), new C12232f(interfaceC8534kM11030a), new C12233g(interfaceC8534kM11030a), c0658f);
        this.f44012d = new C19345h();
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(244174226);
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f44012d), C1853i.m3073c(-1404104494, true, new C12227a(), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f44012d;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        Uri uri;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(PathRoomFragment.INTENT_KEY_PATH) : null;
        this.f44009a = (string == null || (uri = Uri.parse(string)) == null) ? null : uri.getQueryParameter("containers");
        Bundle arguments2 = getArguments();
        HashMap map = arguments2 != null ? (HashMap) ExtensionsKt.m19306l(arguments2, PathRoomFragment.INTENT_KEY_QUERY_PARAMETERS, HashMap.class) : null;
        Object obj = map != null ? map : null;
        if (obj == null) {
            obj = C10086y.f36820a;
        }
        this.f44010b = obj;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 7381. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: t1 */
    public final void m16220t1(com.apple.android.music.concerts.InterfaceC12277x r20, p984z0.InterfaceC25604n r21, int r22) {
        /*
            Method dump skipped, instruction units count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubRoomFragment.m16220t1(com.apple.android.music.concerts.x, z0.n, int):void");
    }
}
