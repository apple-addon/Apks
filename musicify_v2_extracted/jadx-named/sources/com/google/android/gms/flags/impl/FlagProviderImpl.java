package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.google.android.gms.common.util.DynamiteApi;
import p014Ae.AbstractBinderC0130b;
import p036Be.C0378f;
import p036Be.CallableC0373a;
import p036Be.CallableC0374b;
import p036Be.CallableC0375c;
import p036Be.CallableC0376d;
import p227Ke.C3294c;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@DynamiteApi
public class FlagProviderImpl extends AbstractBinderC0130b {

    /* JADX INFO: renamed from: f */
    public boolean f54297f = false;

    /* JADX INFO: renamed from: g */
    public SharedPreferences f54298g;

    @Override // p014Ae.InterfaceC0131c
    public boolean getBooleanFlagValue(String str, boolean z10, int i10) {
        if (!this.f54297f) {
            return z10;
        }
        SharedPreferences sharedPreferences = this.f54298g;
        Boolean boolValueOf = Boolean.valueOf(z10);
        try {
            boolValueOf = (Boolean) C3294c.m5173a(new CallableC0373a(sharedPreferences, str, boolValueOf));
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return boolValueOf.booleanValue();
    }

    @Override // p014Ae.InterfaceC0131c
    public int getIntFlagValue(String str, int i10, int i11) {
        if (!this.f54297f) {
            return i10;
        }
        SharedPreferences sharedPreferences = this.f54298g;
        Integer numValueOf = Integer.valueOf(i10);
        try {
            numValueOf = (Integer) C3294c.m5173a(new CallableC0374b(sharedPreferences, str, numValueOf));
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return numValueOf.intValue();
    }

    @Override // p014Ae.InterfaceC0131c
    public long getLongFlagValue(String str, long j10, int i10) {
        if (!this.f54297f) {
            return j10;
        }
        SharedPreferences sharedPreferences = this.f54298g;
        Long lValueOf = Long.valueOf(j10);
        try {
            lValueOf = (Long) C3294c.m5173a(new CallableC0375c(sharedPreferences, str, lValueOf));
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return lValueOf.longValue();
    }

    @Override // p014Ae.InterfaceC0131c
    public String getStringFlagValue(String str, String str2, int i10) {
        if (this.f54297f) {
            try {
                return (String) C3294c.m5173a(new CallableC0376d(this.f54298g, str, str2));
            } catch (Exception e10) {
                String strValueOf = String.valueOf(e10.getMessage());
                if (strValueOf.length() != 0) {
                    "Flag value not available, returning default: ".concat(strValueOf);
                }
            }
        }
        return str2;
    }

    @Override // p014Ae.InterfaceC0131c
    public void init(InterfaceC23743a interfaceC23743a) {
        Context context = (Context) BinderC23744b.m30098j1(interfaceC23743a);
        if (this.f54297f) {
            return;
        }
        try {
            this.f54298g = C0378f.m649a(context.createPackageContext("com.google.android.gms", 0));
            this.f54297f = true;
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Could not retrieve sdk flags, continuing with defaults: ".concat(strValueOf);
            }
        }
    }
}
