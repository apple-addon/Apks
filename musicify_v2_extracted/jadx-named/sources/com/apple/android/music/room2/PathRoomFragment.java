package com.apple.android.music.room2;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10077p;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p010Aa.C0095a;
import p010Aa.C0099e;
import p010Aa.C0100f;
import p010Aa.C0101g;
import p010Aa.C0102h;
import p010Aa.C0103i;
import p010Aa.C0104j;
import p010Aa.C0105k;
import p010Aa.C0106l;
import p010Aa.C0107m;
import p010Aa.C0108n;
import p010Aa.C0109o;
import p032Ba.C0280C;
import p039Bh.C0404b;
import p149Gj.C1710a;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2444A;
import p294O0.InterfaceC4280i;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p368Rb.C5080z;
import p377S.C5559T0;
import p389Sb.C5852E1;
import p389Sb.C5854E3;
import p389Sb.C5896K3;
import p389Sb.C6045f1;
import p389Sb.C6157v;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p437V.C6929c;
import p437V.InterfaceC6912M;
import p437V.InterfaceC6950v;
import p437V.InterfaceC6952x;
import p466W8.EnumC7426c;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0014\u001a\u00020\u0013*\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0014\u001a\u00020\u0013*\u00020\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010&J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J'\u00102\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020*2\u0006\u00101\u001a\u000200H\u0003¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u00105R$\u00108\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010&\"\u0004\b;\u0010<R<\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR$\u0010/\u001a\u00020*2\u0006\u0010>\u001a\u00020*8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b/\u0010C\u001a\u0004\b/\u0010,R\u001b\u0010I\u001a\u00020D8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010M\u001a\u0002008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010L¨\u0006P²\u0006\f\u0010.\u001a\u00020-8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/room2/PathRoomFragment;", "LYb/i;", "<init>", "()V", "", "", "types", "type", "LW8/c;", "getGridStyle", "(Ljava/util/Set;Ljava/lang/String;Lz0/n;I)LW8/c;", "getGridStyleFromType", "(Ljava/lang/String;Lz0/n;I)LW8/c;", "LU/E;", "title", "subtitle", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "headers", "(LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "LBa/C$d;", "rememberActionItems", "(Lz0/n;I)Ljava/util/List;", "LV/M;", "(LV/M;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "PageContent", "(Lz0/n;I)V", "Lcom/apple/android/music/common/v0;", "newFavoriteStateItem", "reloadFromFavoriteUpdateEvent", "(Lcom/apple/android/music/common/v0;)V", "getMetricPageType", "()Ljava/lang/String;", "getMetricPageId", "getPageUrl", "getMetricPageUrl", "", "isMetricImpressionEnabled", "()Z", "Lcom/apple/android/music/room2/b;", "roomUiState", "isExpandedDisplayStyle", "LZb/g;", "mixedContentLockupFactory", "RoomContent", "(Lcom/apple/android/music/room2/b;ZLZb/g;Lz0/n;I)V", "getExpandedDisplayStyleFromType", "(Ljava/lang/String;)Z", "ignoreStartPaddingOnStackedList", "ignoreEndPaddingOnStackedList", "path", "Ljava/lang/String;", "getPath", "setPath", "(Ljava/lang/String;)V", "", "value", "extraQueryParams", "Ljava/util/Map;", "getExtraQueryParams", "()Ljava/util/Map;", "Z", "Lcom/apple/android/music/room2/PathRoomViewModel;", "viewModel$delegate", "Lai/k;", "getViewModel", "()Lcom/apple/android/music/room2/PathRoomViewModel;", "viewModel", "lockupFactory$delegate", "getLockupFactory", "()LZb/g;", "lockupFactory", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class PathRoomFragment extends AbstractC7975i {
    public static final int $stable = 8;
    public static final String INTENT_KEY_ACTION_BAR_TITLE = "intent_key_action_bar_title";
    public static final String INTENT_KEY_IS_EXPANDED_DISPLAY_STYLE = "key_is_expanded_display_style";
    public static final String INTENT_KEY_PATH = "intent_key_path";
    public static final String INTENT_KEY_QUERY_PARAMETERS = "intent_key_query_parameters";
    private static final String TAG = "PathRoomFragment";
    private Map<String, String> extraQueryParams = C10086y.f36820a;
    private boolean isExpandedDisplayStyle;

    /* JADX INFO: renamed from: lockupFactory$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k lockupFactory;
    private String path;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k viewModel;

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14597b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f50021b;

        public C14597b(InterfaceC25623t0 interfaceC25623t0) {
            this.f50021b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                interfaceC25604n2.mo31810P(1269355015);
                InterfaceC25623t0 interfaceC25623t0 = this.f50021b;
                boolean z10 = PathRoomFragment.PageContent$lambda$3(interfaceC25623t0) instanceof InterfaceC14612b.c;
                PathRoomFragment pathRoomFragment = PathRoomFragment.this;
                if (z10) {
                    Unit unit = Unit.f64582a;
                    interfaceC25604n2.mo31810P(1269357450);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(pathRoomFragment);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C14611a(pathRoomFragment, null);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
                }
                interfaceC25604n2.mo31804J();
                pathRoomFragment.RoomContent(PathRoomFragment.PageContent$lambda$3(interfaceC25623t0), pathRoomFragment.getIsExpandedDisplayStyle(), pathRoomFragment.getMixedContentLockupFactory(), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14598c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EnumC7426c f50022a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20704w f50023b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f50024c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f50025d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC14612b.c f50026e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ PathRoomFragment f50027f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f50028g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f50029h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f50030j;

        public C14598c(EnumC7426c enumC7426c, C20704w c20704w, boolean z10, boolean z11, InterfaceC14612b.c cVar, PathRoomFragment pathRoomFragment, String str, boolean z12, boolean z13) {
            this.f50022a = enumC7426c;
            this.f50023b = c20704w;
            this.f50024c = z10;
            this.f50025d = z11;
            this.f50026e = cVar;
            this.f50027f = pathRoomFragment;
            this.f50028g = str;
            this.f50029h = z12;
            this.f50030j = z13;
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
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC21233l interfaceC21233l;
            int i10;
            InterfaceC25604n interfaceC25604n2;
            InterfaceC21233l interfaceC21233l2;
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n3.mo31820j()) {
                interfaceC25604n3.mo31803I();
            } else {
                EnumC7426c enumC7426c = EnumC7426c.edgeToEdge;
                Object obj = InterfaceC25604n.a.f87992a;
                EnumC7426c enumC7426c2 = this.f50022a;
                PathRoomFragment pathRoomFragment = this.f50027f;
                C20704w c20704w = this.f50023b;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                boolean z10 = true;
                boolean z11 = this.f50025d;
                boolean z12 = this.f50024c;
                InterfaceC14612b.c cVar = this.f50026e;
                if (enumC7426c2 == enumC7426c) {
                    interfaceC25604n3.mo31810P(-1719595157);
                    InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(aVar, c20704w, 0.0f, 6);
                    C6157v c6157v = C6157v.f20766a;
                    interfaceC25604n3.mo31810P(-1579486058);
                    boolean z13 = z12 || !z11 || C5054I.m7345a(interfaceC25604n3);
                    interfaceC25604n3.mo31804J();
                    c6157v.getClass();
                    C5559T0 c5559t0M8445e = C6157v.m8445e(z13, 0.0f, interfaceC25604n3, C13449BR.showDescription, 2);
                    List<MediaEntity> list = cVar.f50058d;
                    String str = this.f50028g;
                    boolean z14 = pathRoomFragment.ignoreStartPaddingOnStackedList(str) && !this.f50029h;
                    boolean zIgnoreEndPaddingOnStackedList = pathRoomFragment.ignoreEndPaddingOnStackedList(str);
                    if (z12) {
                        interfaceC25604n3.mo31810P(-1718990068);
                        interfaceC25604n3.mo31810P(-1579470802);
                        boolean zMo31797C = interfaceC25604n3.mo31797C(pathRoomFragment) | interfaceC25604n3.mo31797C(cVar);
                        Object objMo31795A = interfaceC25604n3.mo31795A();
                        if (zMo31797C || objMo31795A == obj) {
                            objMo31795A = new C0102h(pathRoomFragment, 0, cVar);
                            interfaceC25604n3.mo31830t(objMo31795A);
                        }
                        interfaceC21233l2 = (InterfaceC21233l) objMo31795A;
                        interfaceC25604n3.mo31804J();
                        interfaceC25604n3.mo31804J();
                    } else if (z11) {
                        interfaceC25604n3.mo31810P(-1718529036);
                        interfaceC25604n3.mo31810P(-1579455930);
                        boolean zMo31797C2 = interfaceC25604n3.mo31797C(pathRoomFragment) | interfaceC25604n3.mo31797C(cVar);
                        Object objMo31795A2 = interfaceC25604n3.mo31795A();
                        if (zMo31797C2 || objMo31795A2 == obj) {
                            objMo31795A2 = new C0103i(pathRoomFragment, 0, cVar);
                            interfaceC25604n3.mo31830t(objMo31795A2);
                        }
                        interfaceC21233l2 = (InterfaceC21233l) objMo31795A2;
                        interfaceC25604n3.mo31804J();
                        interfaceC25604n3.mo31804J();
                    } else {
                        interfaceC25604n3.mo31810P(-1718198793);
                        interfaceC25604n3.mo31804J();
                        interfaceC21233l2 = null;
                    }
                    boolean z15 = this.f50030j || pathRoomFragment.getExpandedDisplayStyleFromType(str);
                    interfaceC25604n3.mo31810P(-1579442191);
                    boolean zMo31797C3 = interfaceC25604n3.mo31797C(pathRoomFragment);
                    Object objMo31795A3 = interfaceC25604n3.mo31795A();
                    if (zMo31797C3 || objMo31795A3 == obj) {
                        objMo31795A3 = new C0104j(pathRoomFragment, 0);
                        interfaceC25604n3.mo31830t(objMo31795A3);
                    }
                    InterfaceC21238q interfaceC21238q = (InterfaceC21238q) objMo31795A3;
                    interfaceC25604n3.mo31804J();
                    interfaceC25604n3.mo31810P(-1579429910);
                    boolean zMo31797C4 = interfaceC25604n3.mo31797C(pathRoomFragment);
                    Object objMo31795A4 = interfaceC25604n3.mo31795A();
                    if (zMo31797C4 || objMo31795A4 == obj) {
                        objMo31795A4 = new C0105k(pathRoomFragment, 0);
                        interfaceC25604n3.mo31830t(objMo31795A4);
                    }
                    interfaceC25604n3.mo31804J();
                    i10 = 0;
                    C5896K3.m8339a(interfaceC4280iM2925k, list, interfaceC21233l2, null, z14, zIgnoreEndPaddingOnStackedList, interfaceC21238q, (InterfaceC21237p) objMo31795A4, z15, c5559t0M8445e, interfaceC25604n3, 0, 8);
                    InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
                    interfaceC25604n4.mo31804J();
                    interfaceC25604n2 = interfaceC25604n4;
                } else {
                    interfaceC25604n3.mo31810P(-1717321927);
                    InterfaceC4280i interfaceC4280iM2925k2 = C1715f.m2925k(aVar, c20704w, 0.0f, 6);
                    C6157v c6157v2 = C6157v.f20766a;
                    interfaceC25604n3.mo31810P(-1579412394);
                    if (!z12 && z11 && !C5054I.m7345a(interfaceC25604n3)) {
                        z10 = false;
                    }
                    interfaceC25604n3.mo31804J();
                    c6157v2.getClass();
                    C5559T0 c5559t0M8445e2 = C6157v.m8445e(z10, 0.0f, interfaceC25604n3, C13449BR.showDescription, 2);
                    List<MediaEntity> list2 = cVar.f50058d;
                    if (z12) {
                        interfaceC25604n3.mo31810P(-1716847751);
                        interfaceC25604n3.mo31810P(-1579401695);
                        boolean zMo31797C5 = interfaceC25604n3.mo31797C(pathRoomFragment) | interfaceC25604n3.mo31797C(cVar);
                        Object objMo31795A5 = interfaceC25604n3.mo31795A();
                        if (zMo31797C5 || objMo31795A5 == obj) {
                            objMo31795A5 = new C0106l(pathRoomFragment, 0, cVar);
                            interfaceC25604n3.mo31830t(objMo31795A5);
                        }
                        interfaceC21233l = (InterfaceC21233l) objMo31795A5;
                        interfaceC25604n3.mo31804J();
                        interfaceC25604n3.mo31804J();
                    } else if (z11) {
                        interfaceC25604n3.mo31810P(-1716460716);
                        interfaceC25604n3.mo31810P(-1579389210);
                        boolean zMo31797C6 = interfaceC25604n3.mo31797C(pathRoomFragment) | interfaceC25604n3.mo31797C(cVar);
                        Object objMo31795A6 = interfaceC25604n3.mo31795A();
                        if (zMo31797C6 || objMo31795A6 == obj) {
                            objMo31795A6 = new C0107m(pathRoomFragment, 0, cVar);
                            interfaceC25604n3.mo31830t(objMo31795A6);
                        }
                        interfaceC21233l = (InterfaceC21233l) objMo31795A6;
                        interfaceC25604n3.mo31804J();
                        interfaceC25604n3.mo31804J();
                    } else {
                        interfaceC25604n3.mo31810P(-1716130473);
                        interfaceC25604n3.mo31804J();
                        interfaceC21233l = null;
                    }
                    interfaceC25604n3.mo31810P(-1579375471);
                    boolean zMo31797C7 = interfaceC25604n3.mo31797C(pathRoomFragment);
                    Object objMo31795A7 = interfaceC25604n3.mo31795A();
                    if (zMo31797C7 || objMo31795A7 == obj) {
                        objMo31795A7 = new C0108n(pathRoomFragment, 0);
                        interfaceC25604n3.mo31830t(objMo31795A7);
                    }
                    InterfaceC21238q interfaceC21238q2 = (InterfaceC21238q) objMo31795A7;
                    interfaceC25604n3.mo31804J();
                    interfaceC25604n3.mo31810P(-1579363190);
                    boolean zMo31797C8 = interfaceC25604n3.mo31797C(pathRoomFragment);
                    Object objMo31795A8 = interfaceC25604n3.mo31795A();
                    if (zMo31797C8 || objMo31795A8 == obj) {
                        objMo31795A8 = new C0109o(pathRoomFragment, 0);
                        interfaceC25604n3.mo31830t(objMo31795A8);
                    }
                    interfaceC25604n3.mo31804J();
                    i10 = 0;
                    C5854E3.m8327a(interfaceC4280iM2925k2, enumC7426c2, list2, null, interfaceC21233l, interfaceC21238q2, (InterfaceC21237p) objMo31795A8, c5559t0M8445e2, interfaceC25604n3, 0, 8);
                    InterfaceC25604n interfaceC25604n5 = interfaceC25604n3;
                    interfaceC25604n5.mo31804J();
                    interfaceC25604n2 = interfaceC25604n5;
                }
                C0280C.f970a.m527a(pathRoomFragment.rememberActionItems(interfaceC25604n2, i10), null, null, null, interfaceC25604n2, 24576, 14);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14600e implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f50031a;

        public C14600e(String str) {
            this.f50031a = str;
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
                C0280C.f970a.m530d(this.f50031a, 0, interfaceC25604n2, C13449BR.showDescription, 2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14601f implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f50032a;

        public C14601f(String str) {
            this.f50032a = str;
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
                C0280C.f970a.m530d(this.f50032a, 0, interfaceC25604n2, C13449BR.showDescription, 2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14602g extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14602g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return PathRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14603h extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14602g f50034a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14603h(C14602g c14602g) {
            super(0);
            this.f50034a = c14602g;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50034a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14604i extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50035a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14604i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50035a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50035a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14605j extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50036a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14605j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50036a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50036a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public PathRoomFragment() {
        C0099e c0099e = new C0099e(this, 0);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14603h(new C14602g()));
        this.viewModel = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(PathRoomViewModel.class), new C14604i(interfaceC8534kM11030a), new C14605j(interfaceC8534kM11030a), c0099e);
        this.lockupFactory = C8535l.m11031b(new C0100f(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC14612b PageContent$lambda$3(InterfaceC25516D1<? extends InterfaceC14612b> interfaceC25516D1) {
        return interfaceC25516D1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void RoomContent(final InterfaceC14612b interfaceC14612b, final boolean z10, final InterfaceC8260g interfaceC8260g, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final boolean z11;
        String type;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1936906301);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC14612b) : c25613qMo31819i.mo31797C(interfaceC14612b) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            z11 = z10;
            i11 |= c25613qMo31819i.mo31813c(z11) ? 32 : 16;
        } else {
            z11 = z10;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c25613qMo31819i.mo31809O(interfaceC8260g) : c25613qMo31819i.mo31797C(interfaceC8260g) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            String string = null;
            if (interfaceC14612b instanceof InterfaceC14612b.b) {
                c25613qMo31819i.mo31810P(-584726120);
                C5852E1.m8325a(null, c25613qMo31819i, 0, 1);
                c25613qMo31819i.m31917Y(false);
            } else if (interfaceC14612b instanceof InterfaceC14612b.a) {
                c25613qMo31819i.mo31810P(-584724122);
                C6045f1.m8398d(((InterfaceC14612b.a) interfaceC14612b).f50053a, null, c25613qMo31819i, 0, 2);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (!(interfaceC14612b instanceof InterfaceC14612b.c)) {
                    throw C2444A.m3845a(-584722170, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(-946298325);
                InterfaceC14612b.c cVar = (InterfaceC14612b.c) interfaceC14612b;
                String str = cVar.f50059e;
                c25613qMo31819i.mo31810P(-584716934);
                boolean zMo31797C = c25613qMo31819i.mo31797C(this);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C0095a(this, 0);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31750c(str, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-584712073);
                List<MediaEntity> list = cVar.f50058d;
                boolean zMo31809O = c25613qMo31819i.mo31809O(list);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    List<MediaEntity> list2 = list;
                    ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MediaEntity) it.next()).getType());
                    }
                    objMo31795A2 = C10083v.m14433R0(arrayList);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                Set<String> set = (Set) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                MediaEntity mediaEntity = (MediaEntity) C10083v.m14448d0(list);
                if (mediaEntity == null || (type = mediaEntity.getType()) == null) {
                    c25613qMo31819i.m31917Y(false);
                    C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        final InterfaceC14612b.c cVar2 = (InterfaceC14612b.c) interfaceC14612b;
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Aa.b
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                PathRoomFragment pathRoomFragment = this.f334a;
                                InterfaceC8260g interfaceC8260g2 = interfaceC8260g;
                                int i12 = i10;
                                return PathRoomFragment.RoomContent$lambda$9(pathRoomFragment, cVar2, z10, interfaceC8260g2, i12, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                        return;
                    }
                    return;
                }
                EnumC7426c gridStyle = getGridStyle(set, type, c25613qMo31819i, (i11 >> 3) & 896);
                if (gridStyle == null) {
                    c25613qMo31819i.m31917Y(false);
                    C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a1 != null) {
                        final InterfaceC14612b.c cVar3 = (InterfaceC14612b.c) interfaceC14612b;
                        c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Aa.c
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                PathRoomFragment pathRoomFragment = this.f339a;
                                InterfaceC8260g interfaceC8260g2 = interfaceC8260g;
                                int i12 = i10;
                                return PathRoomFragment.RoomContent$lambda$10(pathRoomFragment, cVar3, z11, interfaceC8260g2, i12, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                        return;
                    }
                    return;
                }
                boolean z12 = set.size() > 1;
                c25613qMo31819i.mo31810P(-584700968);
                InterfaceC8260g interfaceC8260g2 = z12 ? interfaceC8260g : (InterfaceC8260g) c25613qMo31819i.mo31835y(C5068n.f17229h);
                c25613qMo31819i.m31917Y(false);
                C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
                boolean z13 = cVar.f50056b != null;
                String str2 = cVar.f50055a;
                if (str2 == null) {
                    Bundle arguments = getArguments();
                    if (arguments != null) {
                        string = arguments.getString(INTENT_KEY_ACTION_BAR_TITLE);
                    }
                } else {
                    string = str2;
                }
                C25520F.m31682b(new C25545P0[]{C5068n.f17229h.mo31680b(interfaceC8260g2), C5068n.f17223b.mo31680b(c20704wM2927m)}, C1853i.m3073c(-777207107, true, new C14598c(gridStyle, c20704wM2927m, z13, string != null, (InterfaceC14612b.c) interfaceC14612b, this, type, z12, z10), c25613qMo31819i), c25613qMo31819i, 56);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a2 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a2 != null) {
            c25550s0M31919a2.f87827d = new InterfaceC21237p() { // from class: Aa.d
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PathRoomFragment pathRoomFragment = this.f344a;
                    InterfaceC8260g interfaceC8260g3 = interfaceC8260g;
                    int i12 = i10;
                    return PathRoomFragment.RoomContent$lambda$11(pathRoomFragment, interfaceC14612b, z10, interfaceC8260g3, i12, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoomContent$lambda$10(PathRoomFragment pathRoomFragment, InterfaceC14612b interfaceC14612b, boolean z10, InterfaceC8260g interfaceC8260g, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        pathRoomFragment.RoomContent(interfaceC14612b, z10, interfaceC8260g, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoomContent$lambda$11(PathRoomFragment pathRoomFragment, InterfaceC14612b interfaceC14612b, boolean z10, InterfaceC8260g interfaceC8260g, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        pathRoomFragment.RoomContent(interfaceC14612b, z10, interfaceC8260g, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25546Q RoomContent$lambda$6$lambda$5(PathRoomFragment pathRoomFragment, C25549S DisposableEffect) {
        C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
        C13332c.m16938i(pathRoomFragment, null);
        return new C14599d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoomContent$lambda$9(PathRoomFragment pathRoomFragment, InterfaceC14612b interfaceC14612b, boolean z10, InterfaceC8260g interfaceC8260g, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        pathRoomFragment.RoomContent(interfaceC14612b, z10, interfaceC8260g, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final /* synthetic */ void access$onLockupLongClicked(PathRoomFragment pathRoomFragment, int i10, List list, Bundle bundle) {
        pathRoomFragment.onLockupLongClicked(i10, list, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getExpandedDisplayStyleFromType(String type) {
        return C19981l.m26521c(type, Type.ARTISTS.getType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void headers$default(PathRoomFragment pathRoomFragment, InterfaceC6502E interfaceC6502E, String str, String str2, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: headers");
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            list = null;
        }
        pathRoomFragment.headers(interfaceC6502E, str, str2, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C6929c headers$lambda$2(InterfaceC6952x item) {
        C19981l.m26525g(item, "$this$item");
        return new C6929c(C1710a.m2888b(item.mo9313a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ignoreEndPaddingOnStackedList(String type) {
        return C19981l.m26521c(type, Type.STATIONS.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ignoreStartPaddingOnStackedList(String type) {
        return !C19981l.m26521c(type, Type.CONCERTS.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C5080z lockupFactory_delegate$lambda$1(PathRoomFragment pathRoomFragment) {
        return new C5080z(C0404b.m724e(pathRoomFragment.getArguments()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C9165e0.c viewModel_delegate$lambda$0(PathRoomFragment pathRoomFragment) {
        return new PathRoomViewModel.C14606a(pathRoomFragment.path, pathRoomFragment.extraQueryParams);
    }

    @Override // p508Yb.AbstractC7972f
    public void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-291194700);
        C25520F.m31681a(C5068n.f17229h.mo31680b(getLockupFactory()), C1853i.m3073c(1198349684, true, new C14597b(C21844b.m28510c(getViewModel().getRoomUiStateFlow(), interfaceC25604n)), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    public final Map<String, String> getExtraQueryParams() {
        return this.extraQueryParams;
    }

    public EnumC7426c getGridStyle(Set<String> types, String type, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(types, "types");
        C19981l.m26525g(type, "type");
        interfaceC25604n.mo31810P(-832162827);
        EnumC7426c gridStyleFromType = (types.size() <= 1 || types.contains(Type.STATIONS.getType())) ? getGridStyleFromType(type, interfaceC25604n, (i10 >> 3) & 126) : EnumC7426c.f25137b;
        interfaceC25604n.mo31804J();
        return gridStyleFromType;
    }

    public EnumC7426c getGridStyleFromType(String type, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(type, "type");
        interfaceC25604n.mo31810P(1165175591);
        EnumC7426c enumC7426c = (type.equals(Type.SONGS.getType()) || type.equals(Type.CONCERTS.getType()) || type.equals(Type.STATIONS.getType()) || type.equals(Type.ARTISTS.getType())) ? EnumC7426c.edgeToEdge : EnumC7426c.f25137b;
        interfaceC25604n.mo31804J();
        return enumC7426c;
    }

    @Override // p508Yb.AbstractC7975i
    public InterfaceC8260g getLockupFactory() {
        return (InterfaceC8260g) this.lockupFactory.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageId() {
        InterfaceC14612b value = getViewModel().getRoomUiStateFlow().getValue();
        if (value instanceof InterfaceC14612b.c) {
            return ((InterfaceC14612b.c) value).f50059e;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageType() {
        return "Room";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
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

    public void headers(InterfaceC6502E interfaceC6502E, String str, String str2, List<? extends MediaEntity> list) {
        Bundle arguments;
        C19981l.m26525g(interfaceC6502E, "<this>");
        boolean z10 = isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.m15260c(arguments);
        if (str == null || z10) {
            return;
        }
        InterfaceC6502E.m8744f(interfaceC6502E, null, new C1852h(1712510722, new C14600e(str), true), 3);
    }

    /* JADX INFO: renamed from: isExpandedDisplayStyle, reason: from getter */
    public final boolean getIsExpandedDisplayStyle() {
        return this.isExpandedDisplayStyle;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.path = arguments != null ? arguments.getString(INTENT_KEY_PATH) : null;
        Bundle arguments2 = getArguments();
        HashMap map = arguments2 != null ? (HashMap) ExtensionsKt.m19306l(arguments2, INTENT_KEY_QUERY_PARAMETERS, HashMap.class) : null;
        Map<String, String> map2 = map != null ? map : null;
        if (map2 == null) {
            map2 = C10086y.f36820a;
        }
        this.extraQueryParams = map2;
        Bundle arguments3 = getArguments();
        this.isExpandedDisplayStyle = arguments3 != null ? arguments3.getBoolean(INTENT_KEY_IS_EXPANDED_DISPLAY_STYLE) : false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        getViewModel().reloadPage();
    }

    public List<C0280C.d> rememberActionItems(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1640605215);
        interfaceC25604n.mo31804J();
        return null;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public static /* synthetic */ void headers$default(PathRoomFragment pathRoomFragment, InterfaceC6912M interfaceC6912M, String str, String str2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: headers");
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        pathRoomFragment.headers(interfaceC6912M, str, str2);
    }

    public void headers(InterfaceC6912M interfaceC6912M, String str, String str2) {
        Bundle arguments;
        C19981l.m26525g(interfaceC6912M, "<this>");
        boolean z10 = isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.m15260c(arguments);
        if (str == null || z10) {
            return;
        }
        InterfaceC6912M.m9301c(interfaceC6912M, null, new C0101g(0), new C1852h(425954945, new C14601f(str), true), 5);
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14599d implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
