package com.apple.android.music.lyrics;

import Ba.C;
import Ba.C0982z;
import C4.f;
import Sa.C2130d;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.l;
import p020ai.t;
import p024b0.C3046u0;
import p057cb.C3163g0;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StaticLyricsFragment f45311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f45312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f45313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f45314d;

    public c(StaticLyricsFragment staticLyricsFragment, String str, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f45311a = staticLyricsFragment;
        this.f45312b = str;
        this.f45313c = interfaceC7000t0;
        this.f45314d = interfaceC7000t1;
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
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C c10 = C.f988a;
            Pair pair = (Pair) this.f45313c.getValue();
            List<C.d> list = null;
            SongInfo.SongInfoPtr songInfoPtr = pair != null ? (SongInfo.SongInfoPtr) pair.getFirst() : null;
            Boolean bool = (Boolean) this.f45314d.getValue();
            bool.getClass();
            interfaceC6988n2.P(-129738210);
            if ((songInfoPtr != null ? songInfoPtr.get() : null) != null) {
                InterfaceC7000t0 interfaceC7000t0J = f.j(this.f45311a, interfaceC6988n2);
                boolean translation = songInfoPtr.get().setTranslation(this.f45312b);
                Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
                interfaceC6988n2.P(1136031688);
                boolean zC = interfaceC6988n2.c(translation) | interfaceC6988n2.O(bool) | interfaceC6988n2.O(resources);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    t tVarB = l.b(new C2130d(3));
                    if (translation) {
                        if (bool.equals(Boolean.TRUE)) {
                            List list2 = (List) tVarB.getValue();
                            String string = resources.getString(R.string.lyrics_hide_translation);
                            kotlin.jvm.internal.l.f(string, "getString(...)");
                            list2.add(new C.d(string, R.drawable.ic_navbar_translate_on_30x30, null, null, new C3163g0(interfaceC7000t0J, 1), 12));
                        } else {
                            List list3 = (List) tVarB.getValue();
                            String string2 = resources.getString(R.string.lyrics_show_translation);
                            kotlin.jvm.internal.l.f(string2, "getString(...)");
                            list3.add(new C.d(string2, R.drawable.ic_navbar_translate_24x24, null, null, new C0982z(interfaceC7000t0J, 1), 12));
                        }
                    }
                    List list4 = (List) tVarB.getValue();
                    String string3 = resources.getString(R.string.share_lyrics);
                    kotlin.jvm.internal.l.f(string3, "getString(...)");
                    list4.add(new C.d(string3, R.drawable.ic_navbar_lyricsshare_24x24, null, null, new C3046u0(interfaceC7000t0J, 2), 12));
                    list = tVarB.isInitialized() ? (List) tVarB.getValue() : null;
                    interfaceC6988n2.t(list);
                    objA = list;
                }
                list = (List) objA;
                interfaceC6988n2.J();
            }
            interfaceC6988n2.J();
            c10.a(list, null, null, null, interfaceC6988n2, 24576, 14);
        }
        return Unit.f62964a;
    }
}
