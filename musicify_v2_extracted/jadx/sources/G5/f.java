package G5;

import Sb.S0;
import X.U;
import X.X;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Objects;
import kotlin.Unit;
import p033b9.AbstractC3109x;
import p233l0.C5305t;
import p242la.C5328d;
import p242la.C5382v0;
import p506z0.A0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5034b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f5033a = i10;
        this.f5034b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        int iL;
        boolean z10 = false;
        Class<?> clsB = null;
        Object obj = this.f5034b;
        switch (this.f5033a) {
            case 0:
                g gVar = (g) obj;
                F5.d dVar = gVar.f5036b;
                dVar.getClass();
                try {
                    clsB = dVar.b();
                    break;
                } catch (ClassNotFoundException unused) {
                }
                if (clsB != null) {
                    Class<?> clsB2 = gVar.b();
                    Method method = clsB2.getMethod("addWindowLayoutInfoListener", Activity.class, clsB);
                    Method method2 = clsB2.getMethod("removeWindowLayoutInfoListener", clsB);
                    kotlin.jvm.internal.l.d(method);
                    if (Modifier.isPublic(method.getModifiers())) {
                        kotlin.jvm.internal.l.d(method2);
                        if (Modifier.isPublic(method2.getModifiers())) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                return AccountSettingsViewModel.getSignedOutAccountPreference$lambda$19((AccountSettingsViewModel) obj);
            case 2:
                Context applicationContext = ((Application) obj).getApplicationContext();
                int i10 = Oa.o.f14912a;
                SQLiteDatabase sQLiteDatabaseA = new Oa.h(applicationContext).a();
                Oa.i iVarC = Oa.o.c(sQLiteDatabaseA.rawQuery("SELECT * FROM TVRATINGS WHERE countrycode='" + Oa.o.h(applicationContext).toUpperCase() + "'", null));
                iVarC.put(900, applicationContext.getString(R.string.show_settings_default_tv_shows));
                iVarC.put(0, applicationContext.getString(R.string.show_settings_dont_allow_tv_shows));
                sQLiteDatabaseA.close();
                return iVarC;
            case 3:
                ((S0) obj).d();
                return Unit.f62964a;
            case 4:
                U u9 = (U) obj;
                if (u9.f25242k.b()) {
                    A0 a10 = u9.f25249s;
                    if (a10.p() != -1) {
                        iL = a10.p();
                    } else if (Math.abs(u9.m()) >= Math.abs(Math.min(u9.f25247q.A1(X.f25267a), u9.p() / 2.0f) / u9.p())) {
                        iL = ((Boolean) u9.f25230H.getValue()).booleanValue() ? u9.f25236e + 1 : u9.f25236e;
                    } else {
                        iL = u9.l();
                    }
                } else {
                    iL = u9.l();
                }
                return Integer.valueOf(u9.k(iL));
            case 5:
                int i11 = AbstractC3109x.f35576j;
                ((AbstractC3109x) obj).z1();
                return Unit.f62964a;
            case 6:
                ((PlaylistFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.action_more));
                return Unit.f62964a;
            case 7:
                Objects.toString((MediaEntity) obj);
                return Unit.f62964a;
            case 8:
                ((C5305t) obj).f63374Y.h(true);
                return Boolean.TRUE;
            case 9:
                ((C5328d) obj).l.invoke();
                return Unit.f62964a;
            default:
                p308oi.a<Unit> aVar = ((C5382v0) obj).f64201j;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
        }
    }
}
