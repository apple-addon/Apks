package p750le;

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
import je.C19512b;
import je.C19515e;
import je.C19519i;
import ne.C20856m;
import ne.C20864u;
import p001A0.C0012g;
import p144Ge.HandlerC1671f;
import p742l2.C20117a;

/* JADX INFO: renamed from: le.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC20355b0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C20353a0 f66036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractDialogInterfaceOnCancelListenerC20357c0 f66037b;

    public RunnableC20355b0(AbstractDialogInterfaceOnCancelListenerC20357c0 abstractDialogInterfaceOnCancelListenerC20357c0, C20353a0 c20353a0) {
        Objects.requireNonNull(abstractDialogInterfaceOnCancelListenerC20357c0);
        this.f66037b = abstractDialogInterfaceOnCancelListenerC20357c0;
        this.f66036a = c20353a0;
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
        AbstractDialogInterfaceOnCancelListenerC20357c0 abstractDialogInterfaceOnCancelListenerC20357c0 = this.f66037b;
        if (abstractDialogInterfaceOnCancelListenerC20357c0.f66038b) {
            C20353a0 c20353a0 = this.f66036a;
            C19512b c19512b = c20353a0.f66030b;
            if ((c19512b.f62730b == 0 || c19512b.f62731c == null) ? false : true) {
                ?? r10 = abstractDialogInterfaceOnCancelListenerC20357c0.f66062a;
                Activity activityM26830a = abstractDialogInterfaceOnCancelListenerC20357c0.m26830a();
                PendingIntent pendingIntent = c19512b.f62731c;
                C20856m.m27427h(pendingIntent);
                int i10 = c20353a0.f66029a;
                int i11 = GoogleApiActivity.f54252b;
                Intent intent = new Intent(activityM26830a, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i10);
                intent.putExtra("notify_manager", false);
                r10.startActivityForResult(intent, 1);
                return;
            }
            Activity activityM26830a2 = abstractDialogInterfaceOnCancelListenerC20357c0.m26830a();
            int i12 = c19512b.f62730b;
            C19515e c19515e = abstractDialogInterfaceOnCancelListenerC20357c0.f66041e;
            if (c19515e.m25889a(i12, activityM26830a2, null) != null) {
                c19515e.m25887e(abstractDialogInterfaceOnCancelListenerC20357c0.m26830a(), abstractDialogInterfaceOnCancelListenerC20357c0.f66062a, c19512b.f62730b, abstractDialogInterfaceOnCancelListenerC20357c0);
                return;
            }
            if (c19512b.f62730b != 18) {
                abstractDialogInterfaceOnCancelListenerC20357c0.m26821h(c19512b, c20353a0.f66029a);
                return;
            }
            Activity activityM26830a3 = abstractDialogInterfaceOnCancelListenerC20357c0.m26830a();
            ProgressBar progressBar = new ProgressBar(activityM26830a3, null, R.attr.progressBarStyleLarge);
            progressBar.setIndeterminate(true);
            progressBar.setVisibility(0);
            AlertDialog.Builder builder = new AlertDialog.Builder(activityM26830a3);
            builder.setView(progressBar);
            builder.setMessage(C20864u.m27432b(activityM26830a3, 18));
            builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
            AlertDialog alertDialogCreate = builder.create();
            C19515e.m25885g(activityM26830a3, alertDialogCreate, "GooglePlayServicesUpdatingDialog", abstractDialogInterfaceOnCancelListenerC20357c0);
            Context applicationContext = abstractDialogInterfaceOnCancelListenerC20357c0.m26830a().getApplicationContext();
            C0012g c0012g = new C0012g(this, alertDialogCreate);
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            C20331E c20331e = new C20331E(c0012g);
            C20117a.m26663c(applicationContext, c20331e, intentFilter, null, 2);
            c20331e.f65987a = applicationContext;
            if (C19519i.m25892b(applicationContext)) {
                return;
            }
            AbstractDialogInterfaceOnCancelListenerC20357c0 abstractDialogInterfaceOnCancelListenerC20357c1 = this.f66037b;
            abstractDialogInterfaceOnCancelListenerC20357c1.f66039c.set(null);
            HandlerC1671f handlerC1671f = ((C20379s) abstractDialogInterfaceOnCancelListenerC20357c1).f66098g.f66046H;
            handlerC1671f.sendMessage(handlerC1671f.obtainMessage(3));
            if (alertDialogCreate.isShowing()) {
                alertDialogCreate.dismiss();
            }
            synchronized (c20331e) {
                try {
                    Context context = c20331e.f65987a;
                    if (context != null) {
                        context.unregisterReceiver(c20331e);
                    }
                    c20331e.f65987a = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
