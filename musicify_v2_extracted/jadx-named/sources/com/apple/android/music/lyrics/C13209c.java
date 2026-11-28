package com.apple.android.music.lyrics;

import ai.C8535l;
import ai.C8543t;
import android.content.res.Resources;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p032Ba.C0340z;
import p048C4.C0558f;
import p388Sa.C5795d;
import p558b0.C9723u0;
import p581cb.C10237g0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.lyrics.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13209c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ StaticLyricsFragment f46546a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f46547b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f46548c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f46549d;

    public C13209c(StaticLyricsFragment staticLyricsFragment, String str, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f46546a = staticLyricsFragment;
        this.f46547b = str;
        this.f46548c = interfaceC25623t0;
        this.f46549d = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0280C c0280c = C0280C.f970a;
            Pair pair = (Pair) this.f46548c.getValue();
            List<C0280C.d> list = null;
            SongInfo.SongInfoPtr songInfoPtr = pair != null ? (SongInfo.SongInfoPtr) pair.getFirst() : null;
            Boolean bool = (Boolean) this.f46549d.getValue();
            bool.getClass();
            interfaceC25604n2.mo31810P(-129738210);
            if ((songInfoPtr != null ? songInfoPtr.get() : null) != null) {
                InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(this.f46546a, interfaceC25604n2);
                boolean translation = songInfoPtr.get().setTranslation(this.f46547b);
                Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
                interfaceC25604n2.mo31810P(1136031688);
                boolean zMo31813c = interfaceC25604n2.mo31813c(translation) | interfaceC25604n2.mo31809O(bool) | interfaceC25604n2.mo31809O(resources);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31813c || objMo31795A == InterfaceC25604n.a.f87992a) {
                    C8543t c8543tM11031b = C8535l.m11031b(new C5795d(3));
                    if (translation) {
                        if (bool.equals(Boolean.TRUE)) {
                            List list2 = (List) c8543tM11031b.getValue();
                            String string = resources.getString(R.string.lyrics_hide_translation);
                            C19981l.m26524f(string, "getString(...)");
                            list2.add(new C0280C.d(string, R.drawable.ic_navbar_translate_on_30x30, null, null, new C10237g0(interfaceC25623t0M1095j, 1), 12));
                        } else {
                            List list3 = (List) c8543tM11031b.getValue();
                            String string2 = resources.getString(R.string.lyrics_show_translation);
                            C19981l.m26524f(string2, "getString(...)");
                            list3.add(new C0280C.d(string2, R.drawable.ic_navbar_translate_24x24, null, null, new C0340z(interfaceC25623t0M1095j, 1), 12));
                        }
                    }
                    List list4 = (List) c8543tM11031b.getValue();
                    String string3 = resources.getString(R.string.share_lyrics);
                    C19981l.m26524f(string3, "getString(...)");
                    list4.add(new C0280C.d(string3, R.drawable.ic_navbar_lyricsshare_24x24, null, null, new C9723u0(interfaceC25623t0M1095j, 2), 12));
                    list = c8543tM11031b.isInitialized() ? (List) c8543tM11031b.getValue() : null;
                    interfaceC25604n2.mo31830t(list);
                    objMo31795A = list;
                }
                list = (List) objMo31795A;
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31804J();
            c0280c.m527a(list, null, null, null, interfaceC25604n2, 24576, 14);
        }
        return Unit.f64582a;
    }
}
