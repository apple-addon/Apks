package G5;

import E1.M;
import J4.C1483x;
import L0.s;
import X.U;
import android.app.Application;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.R;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Unit;
import p033b9.AbstractC3109x;
import p233l0.C5305t;
import p242la.C5382v0;
import p291o1.C5571k;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5032b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f5031a = i10;
        this.f5032b = obj;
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
    @Override // p308oi.a
    public final Object invoke() {
        boolean z10 = false;
        Object obj = this.f5032b;
        switch (this.f5031a) {
            case 0:
                g gVar = (g) obj;
                Method method = gVar.b().getMethod("getSupportedWindowFeatures", new Class[0]);
                kotlin.jvm.internal.l.d(method);
                if (Modifier.isPublic(method.getModifiers())) {
                    Class<?> clsLoadClass = gVar.f5035a.loadClass("androidx.window.extensions.layout.SupportedWindowFeatures");
                    kotlin.jvm.internal.l.f(clsLoadClass, "loadClass(...)");
                    if (method.getReturnType().equals(clsLoadClass)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                L0.e eVar = (L0.e) obj;
                s<T, Object> sVar = eVar.f11317a;
                T t9 = eVar.f11320d;
                if (t9 != 0) {
                    return sVar.a(eVar, t9);
                }
                throw new IllegalArgumentException("Value should be initialized");
            case 2:
                Context applicationContext = ((Application) obj).getApplicationContext();
                int i10 = Oa.o.f14912a;
                SQLiteDatabase sQLiteDatabaseA = new Oa.h(applicationContext).a();
                Oa.i iVarC = Oa.o.c(sQLiteDatabaseA.rawQuery("SELECT * FROM MOVIESRATINGS WHERE countrycode='" + Oa.o.h(applicationContext).toUpperCase() + "'", null));
                iVarC.put(900, applicationContext.getString(R.string.show_settings_default_movies));
                iVarC.put(0, applicationContext.getString(R.string.show_settings_dont_allow_movies));
                sQLiteDatabaseA.close();
                return iVarC;
            case 3:
                U u9 = (U) obj;
                return Integer.valueOf(u9.f25242k.b() ? u9.f25250t.p() : u9.l());
            case 4:
                int i11 = AbstractC3109x.f35576j;
                ((AbstractC3109x) obj).x1();
                return Unit.f62964a;
            case 5:
                int i12 = FullScreenVideoActivity.f47214n0;
                C1483x mediaBrowser = ((FullScreenVideoActivity) obj).getMediaBrowser();
                return Long.valueOf(mediaBrowser != null ? mediaBrowser.getCurrentPosition() : 0L);
            case 6:
                int i13 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                M9.p.p(M.g(settingsFragment), R.id.settings_motion, null, settingsFragment.f49502d, null, 10);
                return Unit.f62964a;
            case 7:
                C5571k.d((C5305t) obj);
                return Unit.f62964a;
            case 8:
                p308oi.a<Unit> aVar = ((C5382v0) obj).f64200i;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            default:
                ((InterfaceC7000t0) obj).setValue(Boolean.FALSE);
                return Unit.f62964a;
        }
    }
}
