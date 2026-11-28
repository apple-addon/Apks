package com.google.android.gms.flags.impl;

import Ae.b;
import Be.a;
import Be.d;
import Be.f;
import Ke.c;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.google.android.gms.common.util.DynamiteApi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@DynamiteApi
public class FlagProviderImpl extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f52861f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SharedPreferences f52862g;

    @Override // Ae.c
    public boolean getBooleanFlagValue(String str, boolean z10, int i10) {
        if (!this.f52861f) {
            return z10;
        }
        SharedPreferences sharedPreferences = this.f52862g;
        Boolean boolValueOf = Boolean.valueOf(z10);
        try {
            boolValueOf = (Boolean) c.a(new a(sharedPreferences, str, boolValueOf));
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return boolValueOf.booleanValue();
    }

    @Override // Ae.c
    public int getIntFlagValue(String str, int i10, int i11) {
        if (!this.f52861f) {
            return i10;
        }
        SharedPreferences sharedPreferences = this.f52862g;
        Integer numValueOf = Integer.valueOf(i10);
        try {
            numValueOf = (Integer) c.a(new Be.b(sharedPreferences, str, numValueOf));
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return numValueOf.intValue();
    }

    @Override // Ae.c
    public long getLongFlagValue(String str, long j10, int i10) {
        if (!this.f52861f) {
            return j10;
        }
        SharedPreferences sharedPreferences = this.f52862g;
        Long lValueOf = Long.valueOf(j10);
        try {
            lValueOf = (Long) c.a(new Be.c(sharedPreferences, str, lValueOf));
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Flag value not available, returning default: ".concat(strValueOf);
            }
        }
        return lValueOf.longValue();
    }

    @Override // Ae.c
    public String getStringFlagValue(String str, String str2, int i10) {
        if (this.f52861f) {
            try {
                return (String) c.a(new d(this.f52862g, str, str2));
            } catch (Exception e10) {
                String strValueOf = String.valueOf(e10.getMessage());
                if (strValueOf.length() != 0) {
                    "Flag value not available, returning default: ".concat(strValueOf);
                }
            }
        }
        return str2;
    }

    @Override // Ae.c
    public void init(p441ve.a aVar) {
        Context context = (Context) p441ve.b.j1(aVar);
        if (this.f52861f) {
            return;
        }
        try {
            this.f52862g = f.a(context.createPackageContext("com.google.android.gms", 0));
            this.f52861f = true;
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            if (strValueOf.length() != 0) {
                "Could not retrieve sdk flags, continuing with defaults: ".concat(strValueOf);
            }
        }
    }
}
