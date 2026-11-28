package p245le;

import A0.g;
import Ge.f;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.Objects;
import p206je.C5155b;
import p206je.C5158e;
import p206je.i;
import p235l2.a;
import p283ne.C5538m;
import p283ne.C5545u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f64393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f64394b;

    public b0(c0 c0Var, a0 a0Var) {
        Objects.requireNonNull(c0Var);
        this.f64394b = c0Var;
        this.f64393a = a0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, le.g] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object, le.g] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f64394b;
        if (c0Var.f64395b) {
            a0 a0Var = this.f64393a;
            C5155b c5155b = a0Var.f64387b;
            if ((c5155b.f61141b == 0 || c5155b.f61142c == null) ? false : true) {
                ?? r10 = c0Var.f64418a;
                Activity activityA = c0Var.a();
                PendingIntent pendingIntent = c5155b.f61142c;
                C5538m.h(pendingIntent);
                int i10 = a0Var.f64386a;
                int i11 = GoogleApiActivity.f52818b;
                Intent intent = new Intent(activityA, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i10);
                intent.putExtra("notify_manager", false);
                r10.startActivityForResult(intent, 1);
                return;
            }
            Activity activityA2 = c0Var.a();
            int i12 = c5155b.f61141b;
            C5158e c5158e = c0Var.f64398e;
            if (c5158e.a(i12, activityA2, null) != null) {
                c5158e.e(c0Var.a(), c0Var.f64418a, c5155b.f61141b, c0Var);
                return;
            }
            if (c5155b.f61141b != 18) {
                c0Var.h(c5155b, a0Var.f64386a);
                return;
            }
            Activity activityA3 = c0Var.a();
            ProgressBar progressBar = new ProgressBar(activityA3, null, R.attr.progressBarStyleLarge);
            progressBar.setIndeterminate(true);
            progressBar.setVisibility(0);
            AlertDialog.Builder builder = new AlertDialog.Builder(activityA3);
            builder.setView(progressBar);
            builder.setMessage(C5545u.b(activityA3, 18));
            builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
            AlertDialog alertDialogCreate = builder.create();
            C5158e.g(activityA3, alertDialogCreate, "GooglePlayServicesUpdatingDialog", c0Var);
            Context applicationContext = c0Var.a().getApplicationContext();
            g gVar = new g(this, alertDialogCreate);
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            E e10 = new E(gVar);
            a.c(applicationContext, e10, intentFilter, null, 2);
            e10.f64345a = applicationContext;
            if (i.b(applicationContext)) {
                return;
            }
            c0 c0Var2 = this.f64394b;
            c0Var2.f64396c.set(null);
            f fVar = ((C5413s) c0Var2).f64454g.f64403H;
            fVar.sendMessage(fVar.obtainMessage(3));
            if (alertDialogCreate.isShowing()) {
                alertDialogCreate.dismiss();
            }
            synchronized (e10) {
                try {
                    Context context = e10.f64345a;
                    if (context != null) {
                        context.unregisterReceiver(e10);
                    }
                    e10.f64345a = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
