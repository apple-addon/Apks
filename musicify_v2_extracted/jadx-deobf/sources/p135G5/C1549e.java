package p135G5;

import android.app.Application;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.R;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20292v0;
import p089E1.C0953M;
import p196J4.C2806x;
import p234L0.C3412e;
import p234L0.InterfaceC3426s;
import p262M9.C3671p;
import p304Oa.C4431h;
import p304Oa.C4432i;
import p304Oa.C4438o;
import p477X.AbstractC7532U;
import p567b9.AbstractC9903x;
import p740l0.C20101t;
import p786o1.C21008k;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: G5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1549e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5069a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5070b;

    public /* synthetic */ C1549e(Object obj, int i10) {
        this.f5069a = i10;
        this.f5070b = obj;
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
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10 = false;
        Object obj = this.f5070b;
        switch (this.f5069a) {
            case 0:
                C1551g c1551g = (C1551g) obj;
                Method method = c1551g.m2661b().getMethod("getSupportedWindowFeatures", new Class[0]);
                C19981l.m26522d(method);
                if (Modifier.isPublic(method.getModifiers())) {
                    Class<?> clsLoadClass = c1551g.f5073a.loadClass("androidx.window.extensions.layout.SupportedWindowFeatures");
                    C19981l.m26524f(clsLoadClass, "loadClass(...)");
                    if (method.getReturnType().equals(clsLoadClass)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                C3412e c3412e = (C3412e) obj;
                InterfaceC3426s<T, Object> interfaceC3426s = c3412e.f11443a;
                T t9 = c3412e.f11446d;
                if (t9 != 0) {
                    return interfaceC3426s.mo5332a(c3412e, t9);
                }
                throw new IllegalArgumentException("Value should be initialized");
            case 2:
                Context applicationContext = ((Application) obj).getApplicationContext();
                int i10 = C4438o.f15101a;
                SQLiteDatabase sQLiteDatabaseM6749a = new C4431h(applicationContext).m6749a();
                C4432i c4432iM6752c = C4438o.m6752c(sQLiteDatabaseM6749a.rawQuery("SELECT * FROM MOVIESRATINGS WHERE countrycode='" + C4438o.m6757h(applicationContext).toUpperCase() + "'", null));
                c4432iM6752c.put(900, applicationContext.getString(R.string.show_settings_default_movies));
                c4432iM6752c.put(0, applicationContext.getString(R.string.show_settings_dont_allow_movies));
                sQLiteDatabaseM6749a.close();
                return c4432iM6752c;
            case 3:
                AbstractC7532U abstractC7532U = (AbstractC7532U) obj;
                return Integer.valueOf(abstractC7532U.f25580k.mo4864b() ? abstractC7532U.f25589t.mo31950p() : abstractC7532U.m9983l());
            case 4:
                int i11 = AbstractC9903x.f36123j;
                ((AbstractC9903x) obj).m14180x1();
                return Unit.f64582a;
            case 5:
                int i12 = FullScreenVideoActivity.f48494n0;
                C2806x mediaBrowser = ((FullScreenVideoActivity) obj).getMediaBrowser();
                return Long.valueOf(mediaBrowser != null ? mediaBrowser.getCurrentPosition() : 0L);
            case 6:
                int i13 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_motion, null, settingsFragment.f50872d, null, 10);
                return Unit.f64582a;
            case 7:
                C21008k.m27767d((C20101t) obj);
                return Unit.f64582a;
            case 8:
                InterfaceC21222a<Unit> interfaceC21222a = ((C20292v0) obj).f65838i;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            default:
                ((InterfaceC25623t0) obj).setValue(Boolean.FALSE);
                return Unit.f64582a;
        }
    }
}
