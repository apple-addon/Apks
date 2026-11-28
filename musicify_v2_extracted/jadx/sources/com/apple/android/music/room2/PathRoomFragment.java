package com.apple.android.music.room2;

import Aa.m;
import Aa.n;
import Aa.o;
import Ba.C;
import Gj.C1149a;
import J3.A;
import Rb.I;
import Rb.z;
import S.T0;
import Sb.C2189f1;
import Sb.C2298v;
import Sb.E1;
import Sb.E3;
import Sb.K3;
import U.E;
import U.InterfaceC2404d;
import V.C2512c;
import V.InterfaceC2530v;
import V.InterfaceC2532x;
import V.M;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.playback.BR;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p020ai.k;
import p042bi.v;
import p042bi.y;
import p268mh.C5525w;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.P0;
import p506z0.Q;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0014\u001a\u00020\u0013*\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0014\u001a\u00020\u0013*\u00020\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010&J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J'\u00102\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020*2\u0006\u00101\u001a\u000200H\u0003¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u00105R$\u00108\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010&\"\u0004\b;\u0010<R<\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR$\u0010/\u001a\u00020*2\u0006\u0010>\u001a\u00020*8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b/\u0010C\u001a\u0004\b/\u0010,R\u001b\u0010I\u001a\u00020D8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010M\u001a\u0002008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010L¨\u0006P²\u0006\f\u0010.\u001a\u00020-8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/room2/PathRoomFragment;", "LYb/i;", "<init>", "()V", "", "", "types", "type", "LW8/c;", "getGridStyle", "(Ljava/util/Set;Ljava/lang/String;Lz0/n;I)LW8/c;", "getGridStyleFromType", "(Ljava/lang/String;Lz0/n;I)LW8/c;", "LU/E;", "title", "subtitle", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "headers", "(LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "LBa/C$d;", "rememberActionItems", "(Lz0/n;I)Ljava/util/List;", "LV/M;", "(LV/M;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "PageContent", "(Lz0/n;I)V", "Lcom/apple/android/music/common/v0;", "newFavoriteStateItem", "reloadFromFavoriteUpdateEvent", "(Lcom/apple/android/music/common/v0;)V", "getMetricPageType", "()Ljava/lang/String;", "getMetricPageId", "getPageUrl", "getMetricPageUrl", "", "isMetricImpressionEnabled", "()Z", "Lcom/apple/android/music/room2/b;", "roomUiState", "isExpandedDisplayStyle", "LZb/g;", "mixedContentLockupFactory", "RoomContent", "(Lcom/apple/android/music/room2/b;ZLZb/g;Lz0/n;I)V", "getExpandedDisplayStyleFromType", "(Ljava/lang/String;)Z", "ignoreStartPaddingOnStackedList", "ignoreEndPaddingOnStackedList", "path", "Ljava/lang/String;", "getPath", "setPath", "(Ljava/lang/String;)V", "", "value", "extraQueryParams", "Ljava/util/Map;", "getExtraQueryParams", "()Ljava/util/Map;", "Z", "Lcom/apple/android/music/room2/PathRoomViewModel;", "viewModel$delegate", "Lai/k;", "getViewModel", "()Lcom/apple/android/music/room2/PathRoomViewModel;", "viewModel", "lockupFactory$delegate", "getLockupFactory", "()LZb/g;", "lockupFactory", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PathRoomFragment extends Yb.i {
    public static final int $stable = 8;
    public static final String INTENT_KEY_ACTION_BAR_TITLE = "intent_key_action_bar_title";
    public static final String INTENT_KEY_IS_EXPANDED_DISPLAY_STYLE = "key_is_expanded_display_style";
    public static final String INTENT_KEY_PATH = "intent_key_path";
    public static final String INTENT_KEY_QUERY_PARAMETERS = "intent_key_query_parameters";
    private static final String TAG = "PathRoomFragment";
    private Map<String, String> extraQueryParams = y.f36259a;
    private boolean isExpandedDisplayStyle;

    /* JADX INFO: renamed from: lockupFactory$delegate, reason: from kotlin metadata */
    private final k lockupFactory;
    private String path;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final k viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f48660b;

        public b(InterfaceC7000t0 interfaceC7000t0) {
            this.f48660b = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                interfaceC6988n2.P(1269355015);
                InterfaceC7000t0 interfaceC7000t0 = this.f48660b;
                boolean z10 = PathRoomFragment.PageContent$lambda$3(interfaceC7000t0) instanceof com.apple.android.music.room2.b.c;
                PathRoomFragment pathRoomFragment = PathRoomFragment.this;
                if (z10) {
                    Unit unit = Unit.f62964a;
                    interfaceC6988n2.P(1269357450);
                    boolean zC = interfaceC6988n2.C(pathRoomFragment);
                    Object objA = interfaceC6988n2.A();
                    if (zC || objA == InterfaceC6988n.a.f86081a) {
                        objA = new a(pathRoomFragment, null);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    V.g(unit, (p) objA, interfaceC6988n2);
                }
                interfaceC6988n2.J();
                pathRoomFragment.RoomContent(PathRoomFragment.PageContent$lambda$3(interfaceC7000t0), pathRoomFragment.getIsExpandedDisplayStyle(), pathRoomFragment.getMixedContentLockupFactory(), interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W8.c f48661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C5525w f48662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f48663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f48664d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.b.c f48665e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ PathRoomFragment f48666f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f48667g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f48668h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f48669j;

        public c(W8.c cVar, C5525w c5525w, boolean z10, boolean z11, com.apple.android.music.room2.b.c cVar2, PathRoomFragment pathRoomFragment, String str, boolean z12, boolean z13) {
            this.f48661a = cVar;
            this.f48662b = c5525w;
            this.f48663c = z10;
            this.f48664d = z11;
            this.f48665e = cVar2;
            this.f48666f = pathRoomFragment;
            this.f48667g = str;
            this.f48668h = z12;
            this.f48669j = z13;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            l lVar;
            int i10;
            InterfaceC6988n interfaceC6988n2;
            l lVar2;
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n3.j()) {
                interfaceC6988n3.I();
            } else {
                W8.c cVar = W8.c.edgeToEdge;
                Object obj = InterfaceC6988n.a.f86081a;
                W8.c cVar2 = this.f48661a;
                PathRoomFragment pathRoomFragment = this.f48666f;
                C5525w c5525w = this.f48662b;
                O0.i.a aVar = O0.i.a.f14365a;
                boolean z10 = true;
                boolean z11 = this.f48664d;
                boolean z12 = this.f48663c;
                com.apple.android.music.room2.b.c cVar3 = this.f48665e;
                if (cVar2 == cVar) {
                    interfaceC6988n3.P(-1719595157);
                    O0.i iVarK = Gj.f.k(aVar, c5525w, 0.0f, 6);
                    C2298v c2298v = C2298v.f20504a;
                    interfaceC6988n3.P(-1579486058);
                    boolean z13 = z12 || !z11 || I.a(interfaceC6988n3);
                    interfaceC6988n3.J();
                    c2298v.getClass();
                    T0 t0E = C2298v.e(z13, 0.0f, interfaceC6988n3, BR.showDescription, 2);
                    List<MediaEntity> list = cVar3.f48697d;
                    String str = this.f48667g;
                    boolean z14 = pathRoomFragment.ignoreStartPaddingOnStackedList(str) && !this.f48668h;
                    boolean zIgnoreEndPaddingOnStackedList = pathRoomFragment.ignoreEndPaddingOnStackedList(str);
                    if (z12) {
                        interfaceC6988n3.P(-1718990068);
                        interfaceC6988n3.P(-1579470802);
                        boolean zC = interfaceC6988n3.C(pathRoomFragment) | interfaceC6988n3.C(cVar3);
                        Object objA = interfaceC6988n3.A();
                        if (zC || objA == obj) {
                            objA = new Aa.h(pathRoomFragment, 0, cVar3);
                            interfaceC6988n3.t(objA);
                        }
                        lVar2 = (l) objA;
                        interfaceC6988n3.J();
                        interfaceC6988n3.J();
                    } else if (z11) {
                        interfaceC6988n3.P(-1718529036);
                        interfaceC6988n3.P(-1579455930);
                        boolean zC2 = interfaceC6988n3.C(pathRoomFragment) | interfaceC6988n3.C(cVar3);
                        Object objA2 = interfaceC6988n3.A();
                        if (zC2 || objA2 == obj) {
                            objA2 = new Aa.i(pathRoomFragment, 0, cVar3);
                            interfaceC6988n3.t(objA2);
                        }
                        lVar2 = (l) objA2;
                        interfaceC6988n3.J();
                        interfaceC6988n3.J();
                    } else {
                        interfaceC6988n3.P(-1718198793);
                        interfaceC6988n3.J();
                        lVar2 = null;
                    }
                    boolean z15 = this.f48669j || pathRoomFragment.getExpandedDisplayStyleFromType(str);
                    interfaceC6988n3.P(-1579442191);
                    boolean zC3 = interfaceC6988n3.C(pathRoomFragment);
                    Object objA3 = interfaceC6988n3.A();
                    if (zC3 || objA3 == obj) {
                        objA3 = new Aa.j(pathRoomFragment, 0);
                        interfaceC6988n3.t(objA3);
                    }
                    q qVar = (q) objA3;
                    interfaceC6988n3.J();
                    interfaceC6988n3.P(-1579429910);
                    boolean zC4 = interfaceC6988n3.C(pathRoomFragment);
                    Object objA4 = interfaceC6988n3.A();
                    if (zC4 || objA4 == obj) {
                        objA4 = new Aa.k(pathRoomFragment, 0);
                        interfaceC6988n3.t(objA4);
                    }
                    interfaceC6988n3.J();
                    i10 = 0;
                    K3.a(iVarK, list, lVar2, null, z14, zIgnoreEndPaddingOnStackedList, qVar, (p) objA4, z15, t0E, interfaceC6988n3, 0, 8);
                    InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
                    interfaceC6988n4.J();
                    interfaceC6988n2 = interfaceC6988n4;
                } else {
                    interfaceC6988n3.P(-1717321927);
                    O0.i iVarK2 = Gj.f.k(aVar, c5525w, 0.0f, 6);
                    C2298v c2298v2 = C2298v.f20504a;
                    interfaceC6988n3.P(-1579412394);
                    if (!z12 && z11 && !I.a(interfaceC6988n3)) {
                        z10 = false;
                    }
                    interfaceC6988n3.J();
                    c2298v2.getClass();
                    T0 t0E2 = C2298v.e(z10, 0.0f, interfaceC6988n3, BR.showDescription, 2);
                    List<MediaEntity> list2 = cVar3.f48697d;
                    if (z12) {
                        interfaceC6988n3.P(-1716847751);
                        interfaceC6988n3.P(-1579401695);
                        boolean zC5 = interfaceC6988n3.C(pathRoomFragment) | interfaceC6988n3.C(cVar3);
                        Object objA5 = interfaceC6988n3.A();
                        if (zC5 || objA5 == obj) {
                            objA5 = new Aa.l(pathRoomFragment, 0, cVar3);
                            interfaceC6988n3.t(objA5);
                        }
                        lVar = (l) objA5;
                        interfaceC6988n3.J();
                        interfaceC6988n3.J();
                    } else if (z11) {
                        interfaceC6988n3.P(-1716460716);
                        interfaceC6988n3.P(-1579389210);
                        boolean zC6 = interfaceC6988n3.C(pathRoomFragment) | interfaceC6988n3.C(cVar3);
                        Object objA6 = interfaceC6988n3.A();
                        if (zC6 || objA6 == obj) {
                            objA6 = new m(pathRoomFragment, 0, cVar3);
                            interfaceC6988n3.t(objA6);
                        }
                        lVar = (l) objA6;
                        interfaceC6988n3.J();
                        interfaceC6988n3.J();
                    } else {
                        interfaceC6988n3.P(-1716130473);
                        interfaceC6988n3.J();
                        lVar = null;
                    }
                    interfaceC6988n3.P(-1579375471);
                    boolean zC7 = interfaceC6988n3.C(pathRoomFragment);
                    Object objA7 = interfaceC6988n3.A();
                    if (zC7 || objA7 == obj) {
                        objA7 = new n(pathRoomFragment, 0);
                        interfaceC6988n3.t(objA7);
                    }
                    q qVar2 = (q) objA7;
                    interfaceC6988n3.J();
                    interfaceC6988n3.P(-1579363190);
                    boolean zC8 = interfaceC6988n3.C(pathRoomFragment);
                    Object objA8 = interfaceC6988n3.A();
                    if (zC8 || objA8 == obj) {
                        objA8 = new o(pathRoomFragment, 0);
                        interfaceC6988n3.t(objA8);
                    }
                    interfaceC6988n3.J();
                    i10 = 0;
                    E3.a(iVarK2, cVar2, list2, null, lVar, qVar2, (p) objA8, t0E2, interfaceC6988n3, 0, 8);
                    InterfaceC6988n interfaceC6988n5 = interfaceC6988n3;
                    interfaceC6988n5.J();
                    interfaceC6988n2 = interfaceC6988n5;
                }
                C.f988a.a(pathRoomFragment.rememberActionItems(interfaceC6988n2, i10), null, null, null, interfaceC6988n2, 24576, 14);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f48670a;

        public e(String str) {
            this.f48670a = str;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C.f988a.d(this.f48670a, 0, interfaceC6988n2, BR.showDescription, 2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f48671a;

        public f(String str) {
            this.f48671a = str;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C.f988a.d(this.f48671a, 0, interfaceC6988n2, BR.showDescription, 2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return PathRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f48673a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(g gVar) {
            super(0);
            this.f48673a = gVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48673a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48674a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(k kVar) {
            super(0);
            this.f48674a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48674a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48675a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(k kVar) {
            super(0);
            this.f48675a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48675a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public PathRoomFragment() {
        Aa.e eVar = new Aa.e(this, 0);
        k kVarA = p020ai.l.a(p020ai.m.NONE, new h(new g()));
        this.viewModel = a0.a(this, G.f62970a.b(PathRoomViewModel.class), new i(kVarA), new j(kVarA), eVar);
        this.lockupFactory = p020ai.l.b(new Aa.f(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.android.music.room2.b PageContent$lambda$3(D1<? extends com.apple.android.music.room2.b> d10) {
        return d10.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void RoomContent(final com.apple.android.music.room2.b bVar, final boolean z10, final Zb.g gVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final boolean z11;
        String type;
        C6994q c6994qI = interfaceC6988n.i(1936906301);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(bVar) : c6994qI.C(bVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            z11 = z10;
            i11 |= c6994qI.c(z11) ? 32 : 16;
        } else {
            z11 = z10;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c6994qI.O(gVar) : c6994qI.C(gVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(this) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            String string = null;
            if (bVar instanceof com.apple.android.music.room2.b.C0566b) {
                c6994qI.P(-584726120);
                E1.a(null, c6994qI, 0, 1);
                c6994qI.Y(false);
            } else if (bVar instanceof com.apple.android.music.room2.b.a) {
                c6994qI.P(-584724122);
                C2189f1.d(((com.apple.android.music.room2.b.a) bVar).f48692a, null, c6994qI, 0, 2);
                c6994qI.Y(false);
            } else {
                if (!(bVar instanceof com.apple.android.music.room2.b.c)) {
                    throw A.a(-584722170, c6994qI, false);
                }
                c6994qI.P(-946298325);
                com.apple.android.music.room2.b.c cVar = (com.apple.android.music.room2.b.c) bVar;
                String str = cVar.f48698e;
                c6994qI.P(-584716934);
                boolean zC = c6994qI.C(this);
                Object objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    objA = new Aa.a(this, 0);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                V.c(str, (l) objA, c6994qI);
                c6994qI.P(-584712073);
                List<MediaEntity> list = cVar.f48697d;
                boolean zO = c6994qI.O(list);
                Object objA2 = c6994qI.A();
                if (zO || objA2 == c0912a) {
                    List<MediaEntity> list2 = list;
                    ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MediaEntity) it.next()).getType());
                    }
                    objA2 = v.R0(arrayList);
                    c6994qI.t(objA2);
                }
                Set<String> set = (Set) objA2;
                c6994qI.Y(false);
                MediaEntity mediaEntity = (MediaEntity) v.d0(list);
                if (mediaEntity == null || (type = mediaEntity.getType()) == null) {
                    c6994qI.Y(false);
                    S0 s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        final com.apple.android.music.room2.b.c cVar2 = (com.apple.android.music.room2.b.c) bVar;
                        s0A0.f85921d = new p() { // from class: Aa.b
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                PathRoomFragment pathRoomFragment = this.f370a;
                                Zb.g gVar2 = gVar;
                                int i12 = i10;
                                return PathRoomFragment.RoomContent$lambda$9(pathRoomFragment, cVar2, z10, gVar2, i12, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                        return;
                    }
                    return;
                }
                W8.c gridStyle = getGridStyle(set, type, c6994qI, (i11 >> 3) & 896);
                if (gridStyle == null) {
                    c6994qI.Y(false);
                    S0 s0A1 = c6994qI.a0();
                    if (s0A1 != null) {
                        final com.apple.android.music.room2.b.c cVar3 = (com.apple.android.music.room2.b.c) bVar;
                        s0A1.f85921d = new p() { // from class: Aa.c
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                PathRoomFragment pathRoomFragment = this.f375a;
                                Zb.g gVar2 = gVar;
                                int i12 = i10;
                                return PathRoomFragment.RoomContent$lambda$10(pathRoomFragment, cVar3, z11, gVar2, i12, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                        return;
                    }
                    return;
                }
                boolean z12 = set.size() > 1;
                c6994qI.P(-584700968);
                Zb.g gVar2 = z12 ? gVar : (Zb.g) c6994qI.y(Rb.n.f17013h);
                c6994qI.Y(false);
                C5525w c5525wM = Gj.f.m(c6994qI);
                boolean z13 = cVar.f48695b != null;
                String str2 = cVar.f48694a;
                if (str2 == null) {
                    Bundle arguments = getArguments();
                    if (arguments != null) {
                        string = arguments.getString(INTENT_KEY_ACTION_BAR_TITLE);
                    }
                } else {
                    string = str2;
                }
                F.b(new P0[]{Rb.n.f17013h.b(gVar2), Rb.n.f17007b.b(c5525wM)}, H0.i.c(-777207107, true, new c(gridStyle, c5525wM, z13, string != null, (com.apple.android.music.room2.b.c) bVar, this, type, z12, z10), c6994qI), c6994qI, 56);
                c6994qI.Y(false);
            }
        }
        S0 s0A2 = c6994qI.a0();
        if (s0A2 != null) {
            s0A2.f85921d = new p() { // from class: Aa.d
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PathRoomFragment pathRoomFragment = this.f380a;
                    Zb.g gVar3 = gVar;
                    int i12 = i10;
                    return PathRoomFragment.RoomContent$lambda$11(pathRoomFragment, bVar, z10, gVar3, i12, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoomContent$lambda$10(PathRoomFragment pathRoomFragment, com.apple.android.music.room2.b bVar, boolean z10, Zb.g gVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        pathRoomFragment.RoomContent(bVar, z10, gVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoomContent$lambda$11(PathRoomFragment pathRoomFragment, com.apple.android.music.room2.b bVar, boolean z10, Zb.g gVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        pathRoomFragment.RoomContent(bVar, z10, gVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q RoomContent$lambda$6$lambda$5(PathRoomFragment pathRoomFragment, S DisposableEffect) {
        kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
        com.apple.android.music.metrics.c.i(pathRoomFragment, null);
        return new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoomContent$lambda$9(PathRoomFragment pathRoomFragment, com.apple.android.music.room2.b bVar, boolean z10, Zb.g gVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        pathRoomFragment.RoomContent(bVar, z10, gVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final /* synthetic */ void access$onLockupLongClicked(PathRoomFragment pathRoomFragment, int i10, List list, Bundle bundle) {
        pathRoomFragment.onLockupLongClicked(i10, list, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getExpandedDisplayStyleFromType(String type) {
        return kotlin.jvm.internal.l.c(type, Type.ARTISTS.getType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void headers$default(PathRoomFragment pathRoomFragment, E e10, String str, String str2, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: headers");
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            list = null;
        }
        pathRoomFragment.headers(e10, str, str2, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2512c headers$lambda$2(InterfaceC2532x item) {
        kotlin.jvm.internal.l.g(item, "$this$item");
        return new C2512c(C1149a.b(item.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ignoreEndPaddingOnStackedList(String type) {
        return kotlin.jvm.internal.l.c(type, Type.STATIONS.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ignoreStartPaddingOnStackedList(String type) {
        return !kotlin.jvm.internal.l.c(type, Type.CONCERTS.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z lockupFactory_delegate$lambda$1(PathRoomFragment pathRoomFragment) {
        return new z(Bh.b.e(pathRoomFragment.getArguments()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0.c viewModel_delegate$lambda$0(PathRoomFragment pathRoomFragment) {
        return new PathRoomViewModel.a(pathRoomFragment.path, pathRoomFragment.extraQueryParams);
    }

    @Override // Yb.f
    public void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-291194700);
        F.a(Rb.n.f17013h.b(getLockupFactory()), H0.i.c(1198349684, true, new b(p333q3.b.c(getViewModel().getRoomUiStateFlow(), interfaceC6988n)), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    public final Map<String, String> getExtraQueryParams() {
        return this.extraQueryParams;
    }

    public W8.c getGridStyle(Set<String> types, String type, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(types, "types");
        kotlin.jvm.internal.l.g(type, "type");
        interfaceC6988n.P(-832162827);
        W8.c gridStyleFromType = (types.size() <= 1 || types.contains(Type.STATIONS.getType())) ? getGridStyleFromType(type, interfaceC6988n, (i10 >> 3) & 126) : W8.c.f24807b;
        interfaceC6988n.J();
        return gridStyleFromType;
    }

    public W8.c getGridStyleFromType(String type, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(type, "type");
        interfaceC6988n.P(1165175591);
        W8.c cVar = (type.equals(Type.SONGS.getType()) || type.equals(Type.CONCERTS.getType()) || type.equals(Type.STATIONS.getType()) || type.equals(Type.ARTISTS.getType())) ? W8.c.edgeToEdge : W8.c.f24807b;
        interfaceC6988n.J();
        return cVar;
    }

    @Override // Yb.i
    public Zb.g getLockupFactory() {
        return (Zb.g) this.lockupFactory.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageId() {
        com.apple.android.music.room2.b value = getViewModel().getRoomUiStateFlow().getValue();
        if (value instanceof com.apple.android.music.room2.b.c) {
            return ((com.apple.android.music.room2.b.c) value).f48698e;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageType() {
        return "Room";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageUrl() {
        String path = getPageUrl();
        return path == null ? "" : path;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public String getPageUrl() {
        return this.path;
    }

    public final String getPath() {
        return this.path;
    }

    public PathRoomViewModel getViewModel() {
        return (PathRoomViewModel) this.viewModel.getValue();
    }

    public void headers(E e10, String str, String str2, List<? extends MediaEntity> list) {
        Bundle arguments;
        kotlin.jvm.internal.l.g(e10, "<this>");
        boolean z10 = isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.c(arguments);
        if (str == null || z10) {
            return;
        }
        E.f(e10, null, new H0.h(1712510722, new e(str), true), 3);
    }

    /* JADX INFO: renamed from: isExpandedDisplayStyle, reason: from getter */
    public final boolean getIsExpandedDisplayStyle() {
        return this.isExpandedDisplayStyle;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.path = arguments != null ? arguments.getString(INTENT_KEY_PATH) : null;
        Bundle arguments2 = getArguments();
        HashMap map = arguments2 != null ? (HashMap) ExtensionsKt.l(arguments2, INTENT_KEY_QUERY_PARAMETERS, HashMap.class) : null;
        Map<String, String> map2 = map != null ? map : null;
        if (map2 == null) {
            map2 = y.f36259a;
        }
        this.extraQueryParams = map2;
        Bundle arguments3 = getArguments();
        this.isExpandedDisplayStyle = arguments3 != null ? arguments3.getBoolean(INTENT_KEY_IS_EXPANDED_DISPLAY_STYLE) : false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        getViewModel().reloadPage();
    }

    public List<C.d> rememberActionItems(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1640605215);
        interfaceC6988n.J();
        return null;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public static /* synthetic */ void headers$default(PathRoomFragment pathRoomFragment, M m10, String str, String str2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: headers");
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        pathRoomFragment.headers(m10, str, str2);
    }

    public void headers(M m10, String str, String str2) {
        Bundle arguments;
        kotlin.jvm.internal.l.g(m10, "<this>");
        boolean z10 = isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.c(arguments);
        if (str == null || z10) {
            return;
        }
        M.c(m10, null, new Aa.g(0), new H0.h(425954945, new f(str), true), 5);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
