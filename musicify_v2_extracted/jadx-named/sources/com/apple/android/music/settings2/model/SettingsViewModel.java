package com.apple.android.music.settings2.model;

import ai.C8531h;
import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10075n;
import bi.C10076o;
import bi.C10085x;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.EnumC13614O;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.utils.C15568j0;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p034Bc.C0348a;
import p035Bd.C0354c;
import p064Ck.C0662J;
import p067D1.C0767v;
import p083Dh.InterfaceC0876h;
import p1000zh.AbstractC25927m;
import p118F9.C1364j;
import p149Gj.C1732w;
import p150H.C1787a;
import p170I.C2073Q;
import p170I.C2112g1;
import p195J3.C2505j;
import p195J3.C2525t;
import p230Kh.C3327h;
import p239L6.SharedPreferencesOnSharedPreferenceChangeListenerC3477a;
import p279N5.C3847B;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p347Qb.C4777a;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p368Rb.C5065k;
import p388Sa.C5777N;
import p388Sa.C5780Q;
import p388Sa.C5787Y;
import p388Sa.C5788Z;
import p388Sa.C5790a0;
import p388Sa.C5792b0;
import p388Sa.C5794c0;
import p402T4.C6319g;
import p484X6.C7680e;
import p712ja.C19374E0;
import p712ja.C19383J;
import p712ja.C19388L0;
import p712ja.C19412Y;
import p712ja.C19417a0;
import p712ja.C19418a1;
import p712ja.C19422c;
import p712ja.C19441i0;
import p712ja.C19465u0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 ¤\u00012\u00020\u0001:\u0002¥\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J³\u0003\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00112 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\t0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020\u00142\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020\u00062\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b1\u00100J\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b2\u00100J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b3\u00100J\u0013\u00104\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b4\u00100J\r\u00105\u001a\u00020\t¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\t¢\u0006\u0004\b:\u00106J\r\u0010;\u001a\u00020\t¢\u0006\u0004\b;\u00106J\u0017\u0010>\u001a\u00020*2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J+\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\bC\u0010DJ#\u0010E\u001a\u00020B2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\bE\u0010FJ\u001d\u0010G\u001a\u00020B2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\bG\u0010HJM\u0010I\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\bI\u0010JJ'\u0010L\u001a\u00020B2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010K\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u0010MJE\u0010N\u001a\u00020B2 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\t0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0014H\u0002¢\u0006\u0004\bP\u0010QJ5\u0010R\u001a\u00020B2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\bR\u0010SJQ\u0010T\u001a\u00020B2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\bT\u0010UJa\u0010V\u001a\u00020B2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\bV\u0010WJ\u001d\u0010X\u001a\u00020B2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\bX\u0010HJ+\u0010Z\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\bZ\u0010DJ\u001f\u0010[\u001a\u00020B2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020BH\u0002¢\u0006\u0004\b`\u0010aJ=\u0010f\u001a\u00020\u00142\f\u0010b\u001a\b\u0012\u0004\u0012\u00020.0-2\b\u0010A\u001a\u0004\u0018\u00010@2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00180c2\u0006\u0010e\u001a\u00020\u0018H\u0002¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0006H\u0002¢\u0006\u0004\bh\u0010iJ\u0017\u0010j\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bj\u00109J\u0017\u0010k\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bk\u00109J\u0017\u0010l\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bl\u00109J\u0010\u0010m\u001a\u00020\tH\u0082@¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\u0006H\u0002¢\u0006\u0004\bo\u0010iJ\u0017\u0010p\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bp\u00109J\u000f\u0010q\u001a\u00020\u0006H\u0002¢\u0006\u0004\bq\u0010iJ\u000f\u0010r\u001a\u00020\u0006H\u0002¢\u0006\u0004\br\u0010iJ\u0017\u0010s\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bs\u00109J\u0017\u0010v\u001a\u00020\t2\u0006\u0010u\u001a\u00020tH\u0002¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u0014H\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\u0014H\u0002¢\u0006\u0004\b{\u0010QR\u0018\u0010}\u001a\u00020|8\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001e\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001e\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R#\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R \u0010\u008c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0083\u0001R%\u0010\u008e\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001e\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0083\u0001R \u0010(\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b(\u0010\u008f\u0001\u001a\u0005\b(\u0010\u0091\u0001R\u001e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0083\u0001R\u001e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0083\u0001R!\u0010\u001e\u001a\t\u0012\u0004\u0012\u00020\u00140\u008d\u00018\u0006¢\u0006\u000f\n\u0005\b\u001e\u0010\u008f\u0001\u001a\u0006\b\u0095\u0001\u0010\u0091\u0001R\u001e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0083\u0001R!\u0010\"\u001a\t\u0012\u0004\u0012\u00020\u00140\u008d\u00018\u0006¢\u0006\u000f\n\u0005\b\"\u0010\u008f\u0001\u001a\u0006\b\u0097\u0001\u0010\u0091\u0001R\u001e\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0083\u0001R \u0010\u001f\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010\u008f\u0001\u001a\u0005\b\u001f\u0010\u0091\u0001R\u001e\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0083\u0001R \u0010 \u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b \u0010\u008f\u0001\u001a\u0005\b \u0010\u0091\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0083\u0001R#\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u008f\u0001\u001a\u0006\b\u009b\u0001\u0010\u0091\u0001R\u001e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0083\u0001R \u0010!\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b!\u0010\u008f\u0001\u001a\u0005\b!\u0010\u0091\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0083\u0001R \u0010#\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b#\u0010\u008f\u0001\u001a\u0005\b#\u0010\u0091\u0001R\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0083\u0001R \u0010$\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b$\u0010\u008f\u0001\u001a\u0005\b$\u0010\u0091\u0001R\u001e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0083\u0001R \u0010%\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b%\u0010\u008f\u0001\u001a\u0005\b%\u0010\u0091\u0001R\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u0083\u0001R \u0010&\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b&\u0010\u008f\u0001\u001a\u0005\b&\u0010\u0091\u0001R\u001e\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010\u0083\u0001R \u0010'\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b'\u0010\u008f\u0001\u001a\u0005\b'\u0010\u0091\u0001R\u001e\u0010=\u001a\u000b ¢\u0001*\u0004\u0018\u00010<0<8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010£\u0001¨\u0006¦\u0001"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/SettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "isOnline", "Lkotlin/Function0;", "", "onAudioQualityClicked", "onCrossFadeClick", "onEqualizerClick", "onDownloadedMusicClick", "onDownloadLocationClick", "onUpdateImagesClick", "onCellularDataClick", "Lkotlin/Function1;", "onRestrictionClicked", "Lkotlin/Function3;", "", "onWebLinkClicked", "onExternalLinkClicked", "onDiagnosticsPrivacyClick", "", "onThemeSelectionClicked", "onTransferMusicPreferenceClicked", "onMotionClick", "onLyricsSelectionClick", "onPlaybackCacheClicked", "crossFadeSummary", "isSpatialAudioAvailable", "isSpatialAudioEnabled", "isSpatialAudioDownloadEnabled", "downloadLocationSummary", "isListeningHistoryEnabled", "isPinsDownloadEnabled", "isPinsDownloadRowEnabled", "isAddFavoritesToLibraryEnabled", "isAddPlaylistSongsToLibraryEnabled", "isMediaLibraryReady", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/l;Loi/a;Loi/l;Loi/a;Loi/a;Loi/l;Loi/l;Ljava/lang/String;ZZZLjava/lang/String;ZZZZZZ)Ljava/util/List;", "", "LSa/Q;", "getThemeOptions", "()[LSa/Q;", "getLyricsOptions", "getDownloadCellularOptions", "getDownloadWifiOptions", "getPlaybackCacheOptions", "signIn", "()V", "isStarted", "notifyLifecycleStarted", "(Z)V", "confirmSpatialAudioEnabled", "dismissSpatialAudioConfirm", "Landroid/content/pm/PackageInfo;", "packageInfo", "getVersionPreference", "(Landroid/content/pm/PackageInfo;)Lcom/apple/android/music/settings2/model/b;", "LO2/e;", "preferences", "Lcom/apple/android/music/settings2/model/b$a;", "getAppearanceThemePreferencesCategory", "(LO2/e;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "getContentRestrictionsCategory", "(Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "getPrivacyCategory", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getDisplayOptionsCategory", "(LO2/e;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "showDebugSettings", "getDiagnosticsCategory", "(Loi/a;Z)Lcom/apple/android/music/settings2/model/b$a;", "getAboutCategory", "(Loi/q;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "getTermsAndConditionsLink", "()Ljava/lang/String;", "getLibraryCategory", "(Loi/a;ZZZ)Lcom/apple/android/music/settings2/model/b$a;", "getAudioCategory", "(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZ)Lcom/apple/android/music/settings2/model/b$a;", "getDownloadsCategory", "(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZZZ)Lcom/apple/android/music/settings2/model/b$a;", "getDataCategory", "onClick", "getStreamingCacheCategory", "getPlaybackHistoryCategory", "(ZZ)Lcom/apple/android/music/settings2/model/b$a;", "isEnabled", "listeningHistorySummary", "(Z)Ljava/lang/String;", "getSignedOutAccountPreference", "()Lcom/apple/android/music/settings2/model/b$a;", "options", "LO2/e$a;", "preference", "defaultValue", "getDisplayValueForOptions", "([LSa/Q;LO2/e;LO2/e$a;I)Ljava/lang/String;", "readListeningHistoryEnabled", "()Z", "setListeningHistoryEnabled", "setAddFavoritesToLibraryEnabled", "setAddPlaylistSongsToLibraryEnabled", "refreshPinsDownloadRowEnabled", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPinsDownloadEnabled", "setPinsDownloadEnabled", "readSpatialAudioAvailable", "readSpatialAudioEnabled", "onSpatialAudioToggled", "Lcom/apple/android/music/playback/model/DolbyAtmosState;", "state", "setSpatialAudioState", "(Lcom/apple/android/music/playback/model/DolbyAtmosState;)V", "storedLocation", "downloadLocationDisplayName", "(Ljava/lang/String;)Ljava/lang/String;", "readCrossFadeSummary", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "isLifecycleStarted", "LQj/j0;", "LPj/h;", "_signInFinished", "LPj/h;", "LQj/g;", "signInFinished", "LQj/g;", "getSignInFinished", "()LQj/g;", "_preferencesStateFlow", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "_isMediaLibraryReady", "isLoggedIn", "_crossFadeSummary", "getCrossFadeSummary", "_downloadLocationSummary", "getDownloadLocationSummary", "_isSpatialAudioAvailable", "_isSpatialAudioEnabled", "_isSpatialAudioConfirmShown", "isSpatialAudioConfirmShown", "_isSpatialAudioDownloadEnabled", "_isListeningHistoryEnabled", "_isPinsDownloadEnabled", "_isPinsDownloadRowEnabled", "_isAddFavoritesToLibraryEnabled", "_isAddPlaylistSongsToLibraryEnabled", "kotlin.jvm.PlatformType", "Landroid/content/pm/PackageInfo;", "Companion", "j", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "SettingsViewModel";
    private final InterfaceC4871j0<String> _crossFadeSummary;
    private final InterfaceC4871j0<String> _downloadLocationSummary;
    private final InterfaceC4871j0<Boolean> _isAddFavoritesToLibraryEnabled;
    private final InterfaceC4871j0<Boolean> _isAddPlaylistSongsToLibraryEnabled;
    private final InterfaceC4871j0<Boolean> _isListeningHistoryEnabled;
    private final InterfaceC4871j0<Boolean> _isMediaLibraryReady;
    private final InterfaceC4871j0<Boolean> _isPinsDownloadEnabled;
    private final InterfaceC4871j0<Boolean> _isPinsDownloadRowEnabled;
    private final InterfaceC4871j0<Boolean> _isSpatialAudioAvailable;
    private final InterfaceC4871j0<Boolean> _isSpatialAudioConfirmShown;
    private final InterfaceC4871j0<Boolean> _isSpatialAudioDownloadEnabled;
    private final InterfaceC4871j0<Boolean> _isSpatialAudioEnabled;
    private final InterfaceC4871j0<AbstractC4310e> _preferencesStateFlow;
    private final InterfaceC4682h<Boolean> _signInFinished;
    private final InterfaceC4899x0<String> crossFadeSummary;
    private final InterfaceC4899x0<String> downloadLocationSummary;
    private final InterfaceC4899x0<Boolean> isAddFavoritesToLibraryEnabled;
    private final InterfaceC4899x0<Boolean> isAddPlaylistSongsToLibraryEnabled;
    private final InterfaceC4871j0<Boolean> isLifecycleStarted;
    private final InterfaceC4899x0<Boolean> isListeningHistoryEnabled;
    private final InterfaceC4871j0<Boolean> isLoggedIn;
    private final InterfaceC4899x0<Boolean> isMediaLibraryReady;
    private final InterfaceC4899x0<Boolean> isPinsDownloadEnabled;
    private final InterfaceC4899x0<Boolean> isPinsDownloadRowEnabled;
    private final InterfaceC4899x0<Boolean> isSpatialAudioAvailable;
    private final InterfaceC4899x0<Boolean> isSpatialAudioConfirmShown;
    private final InterfaceC4899x0<Boolean> isSpatialAudioDownloadEnabled;
    private final InterfaceC4899x0<Boolean> isSpatialAudioEnabled;
    private final PackageInfo packageInfo;
    private final InterfaceC4899x0<AbstractC4310e> preferencesStateFlow;
    private final C19374E0 settingsManager;
    private final InterfaceC4864g<Boolean> signInFinished;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$1", m24904f = "SettingsViewModel.kt", m24905l = {C13449BR.isActionDisabled}, m24906m = "invokeSuspend")
    public static final class C15076a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51247a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SettingsViewModel f51249a;

            public a(SettingsViewModel settingsViewModel) {
                this.f51249a = settingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f51249a._preferencesStateFlow.emit((AbstractC4310e) obj, continuation);
                return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
            }
        }

        public C15076a(Continuation<? super C15076a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15076a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15076a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51247a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                SettingsViewModel settingsViewModel = SettingsViewModel.this;
                InterfaceC4864g<AbstractC4310e> data = settingsViewModel.getSettingsManager().f61991a.getData();
                a aVar = new a(settingsViewModel);
                this.f51247a = 1;
                if (data.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$2", m24904f = "SettingsViewModel.kt", m24905l = {C13449BR.isCollaborative}, m24906m = "invokeSuspend")
    public static final class C15077b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51250a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SettingsViewModel f51252a;

            public a(SettingsViewModel settingsViewModel) {
                this.f51252a = settingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                SettingsViewModel settingsViewModel = this.f51252a;
                settingsViewModel._downloadLocationSummary.setValue(settingsViewModel.downloadLocationDisplayName((String) obj));
                return Unit.f64582a;
            }
        }

        public C15077b(Continuation<? super C15077b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15077b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15077b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51250a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19383J.f62054a.getClass();
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(C19383J.m25691g().m25678c(C19383J.f62055b, C19383J.f62056c));
                a aVar = new a(SettingsViewModel.this);
                this.f51250a = 1;
                if (interfaceC4864gM16685o.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$3", m24904f = "SettingsViewModel.kt", m24905l = {C13449BR.isLast}, m24906m = "invokeSuspend")
    public static final class C15078c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51253a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public static final a<T> f51255a = new a<>();

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaPlaybackPreferences.getInstance().setAssetCacheSize(((long) ((Number) obj).intValue()) * 1048576);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<Integer> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4864g f51256a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$c$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f51257a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$c$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$3$invokeSuspend$$inlined$map$1$2", m24904f = "SettingsViewModel.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26189a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f51258a;

                    /* JADX INFO: renamed from: b */
                    public int f51259b;

                    public C26189a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f51258a = obj;
                        this.f51259b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f51257a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26189a c26189a;
                    if (continuation instanceof C26189a) {
                        c26189a = (C26189a) continuation;
                        int i10 = c26189a.f51259b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26189a.f51259b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26189a = new C26189a(continuation);
                        }
                    } else {
                        c26189a = new C26189a(continuation);
                    }
                    Object obj2 = c26189a.f51258a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26189a.f51259b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        AbstractC4310e abstractC4310e = (AbstractC4310e) obj;
                        int iIntValue = 200;
                        try {
                            C19465u0.f62547a.getClass();
                            Integer num = (Integer) abstractC4310e.mo6534c(C19465u0.f62562p);
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                        } catch (ClassCastException unused) {
                        }
                        Integer num2 = new Integer(iIntValue);
                        c26189a.f51259b = 1;
                        if (this.f51257a.emit(num2, c26189a) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4864g interfaceC4864g) {
                this.f51256a = interfaceC4864g;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super Integer> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f51256a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        public C15078c(Continuation<? super C15078c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15078c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15078c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51253a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new b(SettingsViewModel.this.getSettingsManager().f61991a.getData()));
                InterfaceC4866h interfaceC4866h = a.f51255a;
                this.f51253a = 1;
                if (interfaceC4864gM16685o.collect(interfaceC4866h, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$4", m24904f = "SettingsViewModel.kt", m24905l = {C13449BR.isPronunciationRtl}, m24906m = "invokeSuspend")
    public static final class C15079d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51261a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public static final a<T> f51263a = new a<>();

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaPlaybackPreferences.getInstance().setVolumeNormalizationEnabled(((Boolean) obj).booleanValue());
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$d$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<Boolean> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4864g f51264a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$d$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f51265a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$d$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$4$invokeSuspend$$inlined$map$1$2", m24904f = "SettingsViewModel.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26190a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f51266a;

                    /* JADX INFO: renamed from: b */
                    public int f51267b;

                    public C26190a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f51266a = obj;
                        this.f51267b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f51265a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26190a c26190a;
                    if (continuation instanceof C26190a) {
                        c26190a = (C26190a) continuation;
                        int i10 = c26190a.f51267b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26190a.f51267b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26190a = new C26190a(continuation);
                        }
                    } else {
                        c26190a = new C26190a(continuation);
                    }
                    Object obj2 = c26190a.f51266a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26190a.f51267b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        C19465u0.f62547a.getClass();
                        Boolean bool = (Boolean) ((AbstractC4310e) obj).mo6534c(C19465u0.f62556j);
                        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
                        c26190a.f51267b = 1;
                        if (this.f51265a.emit(boolValueOf, c26190a) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4864g interfaceC4864g) {
                this.f51264a = interfaceC4864g;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super Boolean> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f51264a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        public C15079d(Continuation<? super C15079d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15079d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15079d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51261a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new b(SettingsViewModel.this.getSettingsManager().f61991a.getData()));
                InterfaceC4866h interfaceC4866h = a.f51263a;
                this.f51261a = 1;
                if (interfaceC4864gM16685o.collect(interfaceC4866h, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$5$1", m24904f = "SettingsViewModel.kt", m24905l = {C13449BR.isUsedInSwipingLists}, m24906m = "invokeSuspend")
    public static final class C15080e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51269a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaLibrary f51270b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SettingsViewModel f51271c;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC0876h {

            /* JADX INFO: renamed from: a */
            public static final a<T> f51272a = new a<>();

            @Override // p083Dh.InterfaceC0876h
            public final boolean test(Object obj) {
                MediaLibrary.MediaLibraryState it = (MediaLibrary.MediaLibraryState) obj;
                C19981l.m26525g(it, "it");
                return it == MediaLibrary.MediaLibraryState.INITIALIZED;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15080e(MediaLibrary mediaLibrary, SettingsViewModel settingsViewModel, Continuation<? super C15080e> continuation) {
            super(2, continuation);
            this.f51270b = mediaLibrary;
            this.f51271c = settingsViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15080e(this.f51270b, this.f51271c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15080e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51269a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C3327h c3327h = new C3327h(this.f51270b.mo15083f().m32276f(a.f51272a));
                    this.f51269a = 1;
                    if (C15515P0.m19376a(c3327h, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                this.f51271c._isMediaLibraryReady.setValue(Boolean.TRUE);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = SettingsViewModel.TAG;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$6", m24904f = "SettingsViewModel.kt", m24905l = {C13449BR.maskResource}, m24906m = "invokeSuspend")
    public static final class C15081f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51273a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SettingsViewModel f51275a;

            public a(SettingsViewModel settingsViewModel) {
                this.f51275a = settingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                Object objRefreshPinsDownloadRowEnabled = this.f51275a.refreshPinsDownloadRowEnabled(continuation);
                return objRefreshPinsDownloadRowEnabled == EnumC18475a.COROUTINE_SUSPENDED ? objRefreshPinsDownloadRowEnabled : Unit.f64582a;
            }
        }

        public C15081f(Continuation<? super C15081f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15081f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15081f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51273a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                SettingsViewModel settingsViewModel = SettingsViewModel.this;
                InterfaceC4871j0 interfaceC4871j0 = settingsViewModel._isMediaLibraryReady;
                a aVar = new a(settingsViewModel);
                this.f51273a = 1;
                if (interfaceC4871j0.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$7", m24904f = "SettingsViewModel.kt", m24905l = {C13449BR.menuItem}, m24906m = "invokeSuspend")
    public static final class C15082g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51276a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SettingsViewModel f51278a;

            public a(SettingsViewModel settingsViewModel) {
                this.f51278a = settingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f51278a._isSpatialAudioDownloadEnabled.setValue(bool);
                return Unit.f64582a;
            }
        }

        public C15082g(Continuation<? super C15082g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15082g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15082g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51276a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19465u0.f62547a.getClass();
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(C19465u0.m25828j().m25678c(C19465u0.f62548b, Boolean.FALSE));
                a aVar = new a(SettingsViewModel.this);
                this.f51276a = 1;
                if (interfaceC4864gM16685o.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$8", m24904f = "SettingsViewModel.kt", m24905l = {C13449BR.monthTextColor}, m24906m = "invokeSuspend")
    public static final class C15083h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51279a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SettingsViewModel f51281a;

            public a(SettingsViewModel settingsViewModel) {
                this.f51281a = settingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f51281a._isAddPlaylistSongsToLibraryEnabled.setValue(Boolean.valueOf(((MediaLibrary.EnumC10497b) obj) == MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToLibrary));
                return Unit.f64582a;
            }
        }

        public C15083h(Continuation<? super C15083h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15083h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15083h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51279a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19412Y c19412y = C19412Y.f62180a;
                c19412y.getClass();
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new C19417a0(C19412Y.m25741j().m25678c(C19412Y.f62166B, Integer.valueOf(C19412Y.f62167C.ordinal())), c19412y));
                a aVar = new a(SettingsViewModel.this);
                this.f51279a = 1;
                if (interfaceC4864gM16685o.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$9", m24904f = "SettingsViewModel.kt", m24905l = {C13449BR.nrPlayShareParticipantsText}, m24906m = "invokeSuspend")
    public static final class C15084i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51282a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$i$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SettingsViewModel f51284a;

            public a(SettingsViewModel settingsViewModel) {
                this.f51284a = settingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f51284a._isAddFavoritesToLibraryEnabled.setValue(Boolean.valueOf(((MediaLibrary.EnumC10496a) obj) == MediaLibrary.EnumC10496a.AddToFavoritesBehaviorAddToLibrary));
                return Unit.f64582a;
            }
        }

        public C15084i(Continuation<? super C15084i> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15084i(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15084i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51282a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19412Y.f62180a.getClass();
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new C6319g(C19412Y.m25741j().m25678c(C19412Y.f62168D, Integer.valueOf(C19412Y.f62169E.ordinal())), 1));
                a aVar = new a(SettingsViewModel.this);
                this.f51282a = 1;
                if (interfaceC4864gM16685o.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15086k extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).onSpatialAudioToggled(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15087l extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            bool2.getClass();
            C19465u0.f62547a.getClass();
            C19465u0.m25828j().m25683h(C19465u0.f62548b, bool2);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15088m extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).setPinsDownloadEnabled(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15089n extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).setAddPlaylistSongsToLibraryEnabled(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15090o extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).setAddFavoritesToLibraryEnabled(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15091p extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).setListeningHistoryEnabled(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$getSignedOutAccountPreference$1$1", m24904f = "SettingsViewModel.kt", m24905l = {1049, 1050}, m24906m = "invokeSuspend")
    public static final class C15092q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51285a;

        public C15092q(Continuation<? super C15092q> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15092q(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15092q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
        
            if (r1.mo6942I(r5, r4) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51285a;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            C7680e c7680e = C7680e.f26212a;
            this.f51285a = 1;
            obj = C7680e.m10212c(c7680e, null, this, 3);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            InterfaceC4682h interfaceC4682h = SettingsViewModel.this._signInFinished;
            this.f51285a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$r */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$notifyLifecycleStarted$1", m24904f = "SettingsViewModel.kt", m24905l = {1109}, m24906m = "invokeSuspend")
    public static final class C15093r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51287a;

        public C15093r(Continuation<? super C15093r> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15093r(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15093r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51287a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f51287a = 1;
                if (SettingsViewModel.this.refreshPinsDownloadRowEnabled(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$s */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel", m24904f = "SettingsViewModel.kt", m24905l = {1217}, m24906m = "refreshPinsDownloadRowEnabled")
    public static final class C15094s extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public InterfaceC4871j0 f51289a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51290b;

        /* JADX INFO: renamed from: d */
        public int f51292d;

        public C15094s(Continuation<? super C15094s> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51290b = obj;
            this.f51292d |= Integer.MIN_VALUE;
            return SettingsViewModel.this.refreshPinsDownloadRowEnabled(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$t */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$setAddFavoritesToLibraryEnabled$1", m24904f = "SettingsViewModel.kt", m24905l = {1176}, m24906m = "invokeSuspend")
    public static final class C15095t extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51293a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaLibrary f51294b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaLibrary.EnumC10496a f51295c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15095t(MediaLibrary mediaLibrary, MediaLibrary.EnumC10496a enumC10496a, Continuation<? super C15095t> continuation) {
            super(2, continuation);
            this.f51294b = mediaLibrary;
            this.f51295c = enumC10496a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15095t(this.f51294b, this.f51295c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15095t) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51293a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AbstractC25927m<C10516c> abstractC25927mMo15062B = this.f51294b.mo15062B(this.f51295c);
                    this.f51293a = 1;
                    obj = C15515P0.m19376a(abstractC25927mMo15062B, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C19981l.m26522d(obj);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = SettingsViewModel.TAG;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$u */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$setAddPlaylistSongsToLibraryEnabled$1", m24904f = "SettingsViewModel.kt", m24905l = {1206}, m24906m = "invokeSuspend")
    public static final class C15096u extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51296a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaLibrary f51297b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaLibrary.EnumC10497b f51298c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15096u(MediaLibrary mediaLibrary, MediaLibrary.EnumC10497b enumC10497b, Continuation<? super C15096u> continuation) {
            super(2, continuation);
            this.f51297b = mediaLibrary;
            this.f51298c = enumC10497b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15096u(this.f51297b, this.f51298c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15096u) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51296a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AbstractC25927m<C10516c> abstractC25927mMo15068I = this.f51297b.mo15068I(this.f51298c);
                    this.f51296a = 1;
                    obj = C15515P0.m19376a(abstractC25927mMo15068I, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C19981l.m26522d(obj);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = SettingsViewModel.TAG;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$v */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$setListeningHistoryEnabled$1", m24904f = "SettingsViewModel.kt", m24905l = {1141}, m24906m = "invokeSuspend")
    public static final class C15097v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51299a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaLibrary f51300b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f51301c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15097v(MediaLibrary mediaLibrary, boolean z10, Continuation<? super C15097v> continuation) {
            super(2, continuation);
            this.f51300b = mediaLibrary;
            this.f51301c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15097v(this.f51300b, this.f51301c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15097v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51299a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AbstractC25927m<SVMediaError> abstractC25927mMo15091o = this.f51300b.mo15091o(!this.f51301c);
                    this.f51299a = 1;
                    obj = C15515P0.m19376a(abstractC25927mMo15091o, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C19981l.m26522d(obj);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = SettingsViewModel.TAG;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$w */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$signIn$1", m24904f = "SettingsViewModel.kt", m24905l = {1066, 1068}, m24906m = "invokeSuspend")
    public static final class C15098w extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public boolean f51302a;

        /* JADX INFO: renamed from: b */
        public int f51303b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$w$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SettingsViewModel$signIn$1$1", m24904f = "SettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ boolean f51305a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f51305a = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return Boolean.valueOf(this.f51305a);
            }
        }

        public C15098w(Continuation<? super C15098w> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C15098w(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15098w) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51303b;
            SettingsViewModel settingsViewModel = SettingsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String unused = SettingsViewModel.TAG;
                C7680e c7680e = C7680e.f26212a;
                this.f51303b = 1;
                obj = C7680e.m10212c(c7680e, null, this, 3);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.f51302a;
                C8541r.m11034b(obj);
            }
            settingsViewModel.isLoggedIn.setValue(Boolean.valueOf(z10));
            return Unit.f64582a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            InterfaceC4871j0 interfaceC4871j0 = settingsViewModel.isLifecycleStarted;
            a aVar = new a(2, null);
            this.f51302a = zBooleanValue;
            this.f51303b = 2;
            if (C12947Q0.m16695y(interfaceC4871j0, aVar, this) != enumC18475a) {
                z10 = zBooleanValue;
                settingsViewModel.isLoggedIn.setValue(Boolean.valueOf(z10));
                return Unit.f64582a;
            }
            return enumC18475a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        Boolean bool = Boolean.TRUE;
        this.isLifecycleStarted = C4903z0.m7132a(bool);
        C4677c c4677cM6971a = C4685k.m6971a(-2, 6, null);
        this._signInFinished = c4677cM6971a;
        this.signInFinished = C12947Q0.m16666D(c4677cM6971a);
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._preferencesStateFlow = c4901y0M7132a;
        this.preferencesStateFlow = C12947Q0.m16676f(c4901y0M7132a);
        Boolean bool2 = Boolean.FALSE;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(bool2);
        this._isMediaLibraryReady = c4901y0M7132a2;
        this.isMediaLibraryReady = C12947Q0.m16676f(c4901y0M7132a2);
        this.isLoggedIn = C4903z0.m7132a(Boolean.valueOf(C0767v.m1394e().m26791a().isLoggedIn()));
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(readCrossFadeSummary());
        this._crossFadeSummary = c4901y0M7132a3;
        this.crossFadeSummary = C12947Q0.m16676f(c4901y0M7132a3);
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a("");
        this._downloadLocationSummary = c4901y0M7132a4;
        this.downloadLocationSummary = C12947Q0.m16676f(c4901y0M7132a4);
        C4901y0 c4901y0M7132a5 = C4903z0.m7132a(Boolean.valueOf(readSpatialAudioAvailable()));
        this._isSpatialAudioAvailable = c4901y0M7132a5;
        this.isSpatialAudioAvailable = C12947Q0.m16676f(c4901y0M7132a5);
        C4901y0 c4901y0M7132a6 = C4903z0.m7132a(Boolean.valueOf(readSpatialAudioEnabled()));
        this._isSpatialAudioEnabled = c4901y0M7132a6;
        this.isSpatialAudioEnabled = C12947Q0.m16676f(c4901y0M7132a6);
        C4901y0 c4901y0M7132a7 = C4903z0.m7132a(bool2);
        this._isSpatialAudioConfirmShown = c4901y0M7132a7;
        this.isSpatialAudioConfirmShown = C12947Q0.m16676f(c4901y0M7132a7);
        C4901y0 c4901y0M7132a8 = C4903z0.m7132a(bool2);
        this._isSpatialAudioDownloadEnabled = c4901y0M7132a8;
        this.isSpatialAudioDownloadEnabled = C12947Q0.m16676f(c4901y0M7132a8);
        C4901y0 c4901y0M7132a9 = C4903z0.m7132a(Boolean.valueOf(readListeningHistoryEnabled()));
        this._isListeningHistoryEnabled = c4901y0M7132a9;
        this.isListeningHistoryEnabled = C12947Q0.m16676f(c4901y0M7132a9);
        C4901y0 c4901y0M7132a10 = C4903z0.m7132a(Boolean.valueOf(readPinsDownloadEnabled()));
        this._isPinsDownloadEnabled = c4901y0M7132a10;
        this.isPinsDownloadEnabled = C12947Q0.m16676f(c4901y0M7132a10);
        C4901y0 c4901y0M7132a11 = C4903z0.m7132a(bool2);
        this._isPinsDownloadRowEnabled = c4901y0M7132a11;
        this.isPinsDownloadRowEnabled = C12947Q0.m16676f(c4901y0M7132a11);
        C4901y0 c4901y0M7132a12 = C4903z0.m7132a(bool2);
        this._isAddFavoritesToLibraryEnabled = c4901y0M7132a12;
        this.isAddFavoritesToLibraryEnabled = C12947Q0.m16676f(c4901y0M7132a12);
        C4901y0 c4901y0M7132a13 = C4903z0.m7132a(bool2);
        this._isAddPlaylistSongsToLibraryEnabled = c4901y0M7132a13;
        this.isAddPlaylistSongsToLibraryEnabled = C12947Q0.m16676f(c4901y0M7132a13);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15076a(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15077b(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15078c(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15079d(null), 3);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            if (((C10503a) mediaLibraryM15114d0).isReady()) {
                c4901y0M7132a2.m7131j(null, bool);
            } else {
                C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15080e(mediaLibraryM15114d0, this, null), 3);
            }
        }
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15081f(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15082g(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15083h(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15084i(null), 3);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.packageInfo = AppleMusicApplication.C10541a.m15195c().getPackageManager().getPackageInfo(AppleMusicApplication.C10541a.m15195c().getPackageName(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String downloadLocationDisplayName(String storedLocation) {
        Resources resources = getApplication().getApplicationContext().getResources();
        String[] stringArray = resources.getStringArray(R.array.download_locations_values);
        C19981l.m26524f(stringArray, "getStringArray(...)");
        int iM14365Y = C10075n.m14365Y(stringArray, storedLocation);
        String[] stringArray2 = resources.getStringArray(R.array.download_locations);
        C19981l.m26524f(stringArray2, "getStringArray(...)");
        String str = (String) C10075n.m14363W(iM14365Y, stringArray2);
        return str == null ? "" : str;
    }

    private final AbstractC15100b.a getAboutCategory(InterfaceC21238q<? super String, ? super String, ? super String, Unit> onWebLinkClicked, InterfaceC21233l<? super String, Unit> onExternalLinkClicked) {
        return new AbstractC15100b.a(C2525t.m4033d(this, R.string.about, "getString(...)"), C10076o.m14390t(new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.login_button_about, "getString(...)"), null, false, null, null, new C5787Y(onWebLinkClicked, this, 0), 382), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.terms_and_conditions, "getString(...)"), null, false, null, null, new C5788Z(onWebLinkClicked, this, 0), 382), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.acknowledgements, "getString(...)"), null, false, null, null, new C5790a0(onWebLinkClicked, 0, this), 382), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.feedback_cta, "getString(...)"), null, false, null, null, new C5792b0(onWebLinkClicked, 0, this), 382), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.get_support, "getString(...)"), null, false, null, null, new C5794c0(onExternalLinkClicked, 0, this), C13449BR.isShowOffYourPlaylistMode)), null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$18(InterfaceC21238q interfaceC21238q, SettingsViewModel settingsViewModel) {
        interfaceC21238q.invoke(C2525t.m4033d(settingsViewModel, R.string.music_and_privacy_title, "getString(...)"), C2525t.m4033d(settingsViewModel, R.string.privacy_link_music, "getString(...)"), null);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$19(InterfaceC21238q interfaceC21238q, SettingsViewModel settingsViewModel) {
        interfaceC21238q.invoke(C2525t.m4033d(settingsViewModel, R.string.terms_and_conditions, "getString(...)"), settingsViewModel.getTermsAndConditionsLink(), null);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$20(InterfaceC21238q interfaceC21238q, SettingsViewModel settingsViewModel) {
        interfaceC21238q.invoke(C2525t.m4033d(settingsViewModel, R.string.acknowledgements, "getString(...)"), C2525t.m4033d(settingsViewModel, R.string.settings_about_acknowledgements_link, "getString(...)"), null);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$21(InterfaceC21238q interfaceC21238q, SettingsViewModel settingsViewModel) {
        interfaceC21238q.invoke(C2525t.m4033d(settingsViewModel, R.string.feedback_cta, "getString(...)"), C2525t.m4033d(settingsViewModel, R.string.feedback_link_music, "getString(...)"), C15568j0.m19459a());
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$22(InterfaceC21233l interfaceC21233l, SettingsViewModel settingsViewModel) {
        String string = settingsViewModel.getApplication().getApplicationContext().getString(R.string.get_support_url);
        C19981l.m26524f(string, "getString(...)");
        interfaceC21233l.invoke(string);
        return Unit.f64582a;
    }

    private final AbstractC15100b.a getAppearanceThemePreferencesCategory(AbstractC4310e preferences, InterfaceC21233l<? super Integer, Unit> onThemeSelectionClicked) {
        return new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.settings_appearance_theme, "getString(...)"), null, false, null, null, new C5065k(2), 510)), null, 59);
    }

    private final AbstractC15100b.a getAudioCategory(InterfaceC21222a<Unit> onAudioQualityClicked, InterfaceC21222a<Unit> onCrossFadeClick, InterfaceC21222a<Unit> onEqualizerClick, String crossFadeSummary, boolean isSpatialAudioAvailable, boolean isSpatialAudioEnabled) {
        String strM4033d = C2525t.m4033d(this, R.string.settings_audio_category_title, "getString(...)");
        AbstractC15100b.b.e eVar = isSpatialAudioAvailable ? new AbstractC15100b.b.e(isSpatialAudioEnabled, C2525t.m4033d(this, R.string.settings_dolby_atmos_preference_title, "getString(...)"), null, false, new C15086k(1, this, SettingsViewModel.class, "onSpatialAudioToggled", "onSpatialAudioToggled(Z)V", 0), 12) : null;
        AbstractC15100b.b.C26191b c26191b = new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.settings_audio_quality_preference_title, "getString(...)"), null, false, null, null, onAudioQualityClicked, 382);
        AbstractC15100b.b.C26191b c26191b2 = new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.setting_enable_crossfade_title, "getString(...)"), crossFadeSummary, false, null, null, onCrossFadeClick, C13449BR.sharedPlaylist);
        AbstractC15100b.b.C26191b c26191b3 = new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.equalizer, "getString(...)"), getApplication().getApplicationContext().getString(R.string.equalizer_description), false, null, null, onEqualizerClick, C13449BR.sharedPlaylist);
        String strM4033d2 = C2525t.m4033d(this, R.string.settings_sound_check, "getString(...)");
        String string = getApplication().getApplicationContext().getString(R.string.settings_sound_check_summary);
        C19465u0.f62547a.getClass();
        return new AbstractC15100b.a(strM4033d, C10075n.m14356P(new AbstractC15100b.b[]{eVar, c26191b, c26191b2, c26191b3, new AbstractC15100b.b.i(new C5777N(C19465u0.f62556j, Boolean.TRUE), strM4033d2, string, null, 24)}), null, 58);
    }

    private final AbstractC15100b.a getContentRestrictionsCategory(final InterfaceC21233l<? super Boolean, Unit> onRestrictionClicked) {
        final boolean zBooleanValue = ((Boolean) ((InterfaceC4899x0) C19388L0.f62098r.getValue()).getValue()).booleanValue();
        return new AbstractC15100b.a(C2525t.m4033d(this, R.string.settings_restrictions, "getString(...)"), C0354c.m568l(new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.settings_content_restrictions, "getString(...)"), getApplication().getApplicationContext().getString(zBooleanValue ? R.string.settings_content_restrictions_on : R.string.settings_content_restrictions_off), false, null, null, new InterfaceC21222a() { // from class: Sa.X
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return SettingsViewModel.getContentRestrictionsCategory$lambda$13(onRestrictionClicked, zBooleanValue);
            }
        }, C13449BR.sharedPlaylist)), null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getContentRestrictionsCategory$lambda$13(InterfaceC21233l interfaceC21233l, boolean z10) {
        interfaceC21233l.invoke(Boolean.valueOf(z10));
        return Unit.f64582a;
    }

    private final AbstractC15100b.a getDataCategory(InterfaceC21222a<Unit> onCellularDataClick) {
        String strM4033d = C2525t.m4033d(this, R.string.setting_data, "getString(...)");
        AbstractC15100b.b.C26191b c26191b = new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.setting_cellular_data, "getString(...)"), getApplication().getApplicationContext().getString(R.string.setting_cellular_data_summary), false, null, null, onCellularDataClick, C13449BR.sharedPlaylist);
        String strM4033d2 = C2525t.m4033d(this, R.string.setting_cellular_data_saver, "getString(...)");
        String string = getApplication().getApplicationContext().getString(R.string.setting_cellular_data_saver_summary);
        C19465u0.f62547a.getClass();
        return new AbstractC15100b.a(strM4033d, C10076o.m14390t(c26191b, new AbstractC15100b.b.i(new C5777N(C19465u0.f62561o, Boolean.FALSE), strM4033d2, string, null, 24)), null, 58);
    }

    private final AbstractC15100b.a getDiagnosticsCategory(InterfaceC21222a<Unit> onDiagnosticsPrivacyClick, boolean showDebugSettings) {
        String strM4033d = C2525t.m4033d(this, R.string.diagnostics_automatic, "getString(...)");
        C19422c.f62311a.getClass();
        ArrayList arrayListM14392v = C10076o.m14392v(new AbstractC15100b.b.i(new C5777N(C19422c.f62294J, Boolean.TRUE), strM4033d, null, new C0348a(1), 12), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.diagnostics_about, "getString(...)"), null, false, null, null, onDiagnosticsPrivacyClick, 382));
        if (showDebugSettings) {
            arrayListM14392v.add(new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.user_debug_setting_preference_title, "getString(...)"), null, false, null, null, onDiagnosticsPrivacyClick, 382));
        }
        return new AbstractC15100b.a(C2525t.m4033d(this, R.string.diagnostics_title, "getString(...)"), arrayListM14392v, null, 58);
    }

    public static /* synthetic */ AbstractC15100b.a getDiagnosticsCategory$default(SettingsViewModel settingsViewModel, InterfaceC21222a interfaceC21222a, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return settingsViewModel.getDiagnosticsCategory(interfaceC21222a, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDiagnosticsCategory$lambda$17(boolean z10) {
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(z10);
        return Unit.f64582a;
    }

    private final AbstractC15100b.a getDisplayOptionsCategory(AbstractC4310e preferences, final InterfaceC21233l<? super Integer, Unit> onThemeSelectionClicked, final InterfaceC21233l<? super Integer, Unit> onLyricsSelectionClick, InterfaceC21222a<Unit> onMotionClick) {
        C19422c.f62311a.getClass();
        AbstractC4310e.a<Integer> aVar = C19422c.f62340v;
        Integer num = (Integer) preferences.mo6534c(aVar);
        final int iIntValue = num != null ? num.intValue() : -1;
        AbstractC4310e.a<Integer> aVar2 = C19441i0.f62425i;
        Integer num2 = (Integer) preferences.mo6534c(aVar2);
        final int iIntValue2 = num2 != null ? num2.intValue() : C19441i0.f62426j;
        if (iIntValue2 == EnumC13614O.PRONUNCIATION.ordinal()) {
            iIntValue2 = EnumC13614O.TRANSLITERATION.ordinal();
        }
        return new AbstractC15100b.a(C2525t.m4033d(this, R.string.settings_display_options, "getString(...)"), C10076o.m14390t(new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.settings_theme_title, "getString(...)"), getDisplayValueForOptions(getThemeOptions(), preferences, aVar, -1), false, null, null, new InterfaceC21222a() { // from class: Sa.V
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return SettingsViewModel.getDisplayOptionsCategory$lambda$15(onThemeSelectionClicked, iIntValue);
            }
        }, 506), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.motion_screen_setting, "getString(...)"), getApplication().getApplicationContext().getString(R.string.motion_screen_setting_summary), false, null, null, onMotionClick, C13449BR.sharedPlaylist), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.lyrics_screen_setting, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_lyrics_larger_text_preference_title, getDisplayValueForOptions(getLyricsOptions(), preferences, aVar2, C19441i0.f62426j)), false, null, null, new InterfaceC21222a() { // from class: Sa.W
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return SettingsViewModel.getDisplayOptionsCategory$lambda$16(onLyricsSelectionClick, iIntValue2);
            }
        }, 506), new AbstractC15100b.b.i(new C5777N(C19422c.f62341w, Boolean.FALSE), C2525t.m4033d(this, R.string.setting_increase_contrast_message, "getString(...)"), getApplication().getApplicationContext().getString(R.string.setting_increase_contrast_description), null, 24)), null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDisplayOptionsCategory$lambda$15(InterfaceC21233l interfaceC21233l, int i10) {
        interfaceC21233l.invoke(Integer.valueOf(i10));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDisplayOptionsCategory$lambda$16(InterfaceC21233l interfaceC21233l, int i10) {
        interfaceC21233l.invoke(Integer.valueOf(i10));
        return Unit.f64582a;
    }

    private final String getDisplayValueForOptions(C5780Q[] options, AbstractC4310e preferences, AbstractC4310e.a<Integer> preference, int defaultValue) {
        C5780Q c5780q;
        C5780Q c5780q2;
        String str;
        Integer num;
        int iIntValue = (preferences == null || (num = (Integer) preferences.mo6534c(preference)) == null) ? defaultValue : num.intValue();
        int length = options.length;
        int i10 = 0;
        while (true) {
            c5780q = null;
            if (i10 >= length) {
                c5780q2 = null;
                break;
            }
            c5780q2 = options[i10];
            if (C19981l.m26521c(c5780q2.f19479a, Integer.valueOf(iIntValue))) {
                break;
            }
            i10++;
        }
        if (c5780q2 != null && (str = c5780q2.f19480b) != null) {
            return str;
        }
        for (C5780Q c5780q3 : options) {
            if (C19981l.m26521c(c5780q3.f19479a, Integer.valueOf(defaultValue))) {
                c5780q = c5780q3;
                break;
            }
        }
        return c5780q != null ? c5780q.f19480b : "";
    }

    private final AbstractC15100b.a getDownloadsCategory(InterfaceC21222a<Unit> onDownloadedMusicClick, InterfaceC21222a<Unit> onDownloadLocationClick, InterfaceC21222a<Unit> onUpdateImagesClick, String downloadLocationSummary, boolean isSpatialAudioAvailable, boolean isSpatialAudioDownloadEnabled, boolean isPinsDownloadEnabled, boolean isPinsDownloadRowEnabled) {
        return new AbstractC15100b.a(C2525t.m4033d(this, R.string.settings_download_category_title, "getString(...)"), C10075n.m14356P(new AbstractC15100b.b[]{new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.downloads, "getString(...)"), downloadLocationSummary, false, null, null, onDownloadLocationClick, C13449BR.sharedPlaylist), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.settings_downloaded_music, "getString(...)"), null, false, null, null, onDownloadedMusicClick, 382), isSpatialAudioAvailable ? new AbstractC15100b.b.e(isSpatialAudioDownloadEnabled, C2525t.m4033d(this, R.string.setting_dolby_atmos_download_title, "getString(...)"), getApplication().getApplicationContext().getString(R.string.setting_dolby_atmos_download_summary), false, new C15087l(1, C19465u0.f62547a, C19465u0.class, "setDolbyAtmosDownloadEnabled", "setDolbyAtmosDownloadEnabled(Z)V", 0), 8) : null, new AbstractC15100b.b.e(isPinsDownloadEnabled, C2525t.m4033d(this, R.string.setting_download_pins_title, "getString(...)"), null, isPinsDownloadRowEnabled, new C15088m(1, this, SettingsViewModel.class, "setPinsDownloadEnabled", "setPinsDownloadEnabled(Z)V", 0), 4), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.setting_update_images, "getString(...)"), null, false, null, null, onUpdateImagesClick, 382)}), null, 58);
    }

    private final AbstractC15100b.a getLibraryCategory(InterfaceC21222a<Unit> onTransferMusicPreferenceClicked, boolean isAddFavoritesToLibraryEnabled, boolean isAddPlaylistSongsToLibraryEnabled, boolean isMediaLibraryReady) {
        int i10 = 2;
        BagConfig bagConfigM3016b = C1787a.m3016b();
        ArrayList arrayListM14392v = C10076o.m14392v(new AbstractC15100b.b.e(isAddPlaylistSongsToLibraryEnabled, C2525t.m4033d(this, R.string.atpwatl_settings_title, "getString(...)"), getApplication().getApplicationContext().getString(R.string.atpwatl_rflwrp_playlist_tracks_settings_subtitle_on), isMediaLibraryReady, new C15089n(1, this, SettingsViewModel.class, "setAddPlaylistSongsToLibraryEnabled", "setAddPlaylistSongsToLibraryEnabled(Z)V", 0)), new AbstractC15100b.b.e(isAddFavoritesToLibraryEnabled, C2525t.m4033d(this, R.string.favorite_tracks_settings_title, "getString(...)"), getApplication().getApplicationContext().getString(R.string.atpwatl_rflwrp_favorite_tracks_settings_subtitle_on), isMediaLibraryReady, new C15090o(1, this, SettingsViewModel.class, "setAddFavoritesToLibraryEnabled", "setAddFavoritesToLibraryEnabled(Z)V", 0)));
        if (bagConfigM3016b != null && bagConfigM3016b.isMliEnabledServerSide()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                arrayListM14392v.add(new AbstractC15100b.b.C26191b(bagConfigM3016b.getMliEntrySettingsTitle(), bagConfigM3016b.getMliEntrySettingsSummary(), this._isMediaLibraryReady.getValue().booleanValue(), null, null, new C2073Q(onTransferMusicPreferenceClicked, i10), 498));
            }
        }
        return new AbstractC15100b.a(C2525t.m4033d(this, R.string.setting_library, "getString(...)"), arrayListM14392v, null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getLibraryCategory$lambda$23(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    private final AbstractC15100b.a getPlaybackHistoryCategory(boolean isListeningHistoryEnabled, boolean isMediaLibraryReady) {
        return new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.e(isListeningHistoryEnabled, C2525t.m4033d(this, R.string.setting_playback_listening_history_title, "getString(...)"), listeningHistorySummary(isListeningHistoryEnabled), isMediaLibraryReady, new C15091p(1, this, SettingsViewModel.class, "setListeningHistoryEnabled", "setListeningHistoryEnabled(Z)V", 0))), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$10(int i10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$11(int i10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$6(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$7(int i10) {
        return Unit.f64582a;
    }

    private final AbstractC15100b.a getPrivacyCategory(InterfaceC21222a<Unit> onDiagnosticsPrivacyClick) {
        String strM4033d = C2525t.m4033d(this, R.string.settings_privacy_section_header, "getString(...)");
        String strM4033d2 = C2525t.m4033d(this, R.string.settings_privacy_share_analytics, "getString(...)");
        C19422c.f62311a.getClass();
        return new AbstractC15100b.a(strM4033d, C10076o.m14390t(new AbstractC15100b.b.i(new C5777N(C19422c.f62323g, Boolean.FALSE), strM4033d2, null, null, 28), new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.settings_about_diagnostics_privacy, "getString(...)"), null, false, null, null, onDiagnosticsPrivacyClick, 510)), null, 58);
    }

    private final AbstractC15100b.a getSignedOutAccountPreference() {
        return new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.sign_in, "getString(...)"), null, false, null, null, new C3847B(this, 3), 382)), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSignedOutAccountPreference$lambda$27(SettingsViewModel settingsViewModel) {
        C4101g.m6221c(C9161c0.m12808a(settingsViewModel), null, null, settingsViewModel.new C15092q(null), 3).mo6129G(new C2112g1(3));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSignedOutAccountPreference$lambda$27$lambda$26(Throwable th2) {
        boolean z10 = th2 instanceof CancellationException;
        return Unit.f64582a;
    }

    private final AbstractC15100b.a getStreamingCacheCategory(AbstractC4310e preferences, final InterfaceC21233l<? super Integer, Unit> onClick) {
        C5780Q[] playbackCacheOptions;
        int length;
        int i10;
        C5780Q c5780q;
        final int iIntValue = 200;
        try {
            C19465u0.f62547a.getClass();
            Integer num = (Integer) preferences.mo6534c(C19465u0.f62562p);
            if (num != null) {
                iIntValue = num.intValue();
            }
            while (true) {
                if (i10 >= length) {
                    c5780q = null;
                    break;
                }
                c5780q = playbackCacheOptions[i10];
                if (C19981l.m26521c(c5780q.f19479a, Integer.valueOf(iIntValue))) {
                    break;
                }
                i10++;
            }
        } catch (ClassCastException unused) {
        }
        playbackCacheOptions = getPlaybackCacheOptions();
        length = playbackCacheOptions.length;
        i10 = 0;
        String str = c5780q != null ? c5780q.f19480b : null;
        if (str == null) {
            str = "";
        }
        return new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.C26191b(C2525t.m4033d(this, R.string.cache_title, "getString(...)"), getApplication().getApplicationContext().getString(R.string.cache_subtitle, str), false, null, null, new InterfaceC21222a() { // from class: Sa.S
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return SettingsViewModel.getStreamingCacheCategory$lambda$25(onClick, iIntValue);
            }
        }, C13449BR.sharedPlaylist)), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStreamingCacheCategory$lambda$25(InterfaceC21233l interfaceC21233l, int i10) {
        interfaceC21233l.invoke(Integer.valueOf(i10));
        return Unit.f64582a;
    }

    private final String getTermsAndConditionsLink() {
        String strM3999e = C2505j.m3999e("tcs_applemusic_", Locale.getDefault().getLanguage(), "_", Locale.getDefault().getCountry(), ".html");
        String strM2297c = C1364j.m2297c("tcs_applemusic_", Locale.getDefault().getLanguage(), ".html");
        String str = "file:///android_asset/tcs_applemusic_" + Locale.ENGLISH + ".html";
        try {
            String[] list = getApplication().getApplicationContext().getAssets().list("");
            if (list != null) {
                if (C10075n.m14354N(list, strM3999e)) {
                    return "file:///android_asset/" + strM3999e;
                }
                if (C10075n.m14354N(list, strM2297c)) {
                    return "file:///android_asset/" + strM2297c;
                }
            }
        } catch (IOException unused) {
        }
        return str;
    }

    private final AbstractC15100b getVersionPreference(PackageInfo packageInfo) {
        int i10 = Calendar.getInstance().get(1);
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.getDefault());
        NumberFormat numberFormat2 = NumberFormat.getInstance(Locale.ENGLISH);
        numberFormat.setGroupingUsed(false);
        numberFormat2.setGroupingUsed(false);
        long j10 = i10;
        String str = numberFormat.format(j10);
        String str2 = numberFormat2.format(j10);
        String string = getApplication().getApplicationContext().getString(R.string.settings_app_version_new, packageInfo.versionName, String.valueOf(packageInfo.getLongVersionCode()));
        C19981l.m26524f(string, "getString(...)");
        String string2 = getApplication().getApplicationContext().getString(R.string.apple_copyright, Integer.valueOf(i10));
        C19981l.m26524f(string2, "getString(...)");
        C19981l.m26522d(str);
        C19981l.m26522d(str2);
        return new AbstractC15100b.b.j(string, C1732w.m2970B(string2, str, str2), 8);
    }

    private final String listeningHistorySummary(boolean isEnabled) {
        int i10;
        boolean zM25765f = C19418a1.m25765f();
        if (isEnabled && zM25765f) {
            i10 = R.string.setting_playback_listening_history_on_summary_u13;
        } else if (isEnabled) {
            i10 = R.string.setting_playback_listening_history_on_summary;
        } else {
            i10 = zM25765f ? R.string.setting_playback_listening_history_off_summary_u13 : R.string.setting_playback_listening_history_off_summary;
        }
        return C2525t.m4033d(this, i10, "getString(...)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSpatialAudioToggled(boolean isEnabled) {
        if (isEnabled) {
            this._isSpatialAudioConfirmShown.setValue(Boolean.TRUE);
        } else {
            setSpatialAudioState(DolbyAtmosState.OFF);
        }
    }

    private final String readCrossFadeSummary() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        C19981l.m26524f(mediaPlaybackPreferences, "getInstance(...)");
        Context applicationContext = getApplication().getApplicationContext();
        int crossFadeState = mediaPlaybackPreferences.getCrossFadeState();
        if (crossFadeState == 1) {
            int crossFadeDuration = mediaPlaybackPreferences.getCrossFadeDuration();
            String quantityString = applicationContext.getResources().getQuantityString(R.plurals.second, crossFadeDuration, Integer.valueOf(crossFadeDuration));
            C19981l.m26522d(quantityString);
            return quantityString;
        }
        if (crossFadeState != 2) {
            String string = applicationContext.getString(R.string.settings_crossfade_automatic_preference_title);
            C19981l.m26524f(string, "getString(...)");
            return string;
        }
        String string2 = applicationContext.getString(R.string.settings_crossfade_off_preference_title);
        C19981l.m26524f(string2, "getString(...)");
        return string2;
    }

    private final boolean readListeningHistoryEnabled() {
        return !MediaPlaybackPreferences.getInstance().isPrivateListeningEnabled();
    }

    private final boolean readPinsDownloadEnabled() {
        return SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(getApplication().getApplicationContext()).f11758a.getBoolean("pins_download", false);
    }

    private final boolean readSpatialAudioAvailable() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        return ((bagConfigM3016b != null && bagConfigM3016b.isEnhancedAudioEnabled()) || MediaPlaybackPreferences.getInstance().isEnhancedAudioEnabled()) && AudioDeviceCapabilities.isDolbyAtmosAvailable(null);
    }

    private final boolean readSpatialAudioEnabled() {
        return MediaPlaybackPreferences.getInstance().getDolbyAtmosState() == DolbyAtmosState.ALWAYS_ON;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object refreshPinsDownloadRowEnabled(Continuation<? super Unit> continuation) {
        C15094s c15094s;
        InterfaceC4871j0<Boolean> interfaceC4871j0;
        InterfaceC4871j0<Boolean> interfaceC4871j1;
        if (continuation instanceof C15094s) {
            c15094s = (C15094s) continuation;
            int i10 = c15094s.f51292d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15094s.f51292d = i10 - Integer.MIN_VALUE;
            } else {
                c15094s = new C15094s(continuation);
            }
        } else {
            c15094s = new C15094s(continuation);
        }
        Object obj = c15094s.f51290b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15094s.f51292d;
        boolean z10 = true;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            interfaceC4871j0 = this._isPinsDownloadRowEnabled;
            if (this._isMediaLibraryReady.getValue().booleanValue()) {
                C19412Y c19412y = C19412Y.f62180a;
                c15094s.f51289a = interfaceC4871j0;
                c15094s.f51292d = 1;
                c19412y.getClass();
                Object objM25680e = C19412Y.m25741j().m25680e(C19412Y.f62187h, Boolean.FALSE, c15094s);
                if (objM25680e == enumC18475a) {
                    return enumC18475a;
                }
                obj = objM25680e;
                interfaceC4871j1 = interfaceC4871j0;
            } else {
                z10 = false;
                interfaceC4871j1 = interfaceC4871j0;
            }
            interfaceC4871j1.setValue(Boolean.valueOf(z10));
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC4871j1 = c15094s.f51289a;
        C8541r.m11034b(obj);
        if (!((Boolean) obj).booleanValue()) {
            interfaceC4871j0 = interfaceC4871j1;
            z10 = false;
            interfaceC4871j1 = interfaceC4871j0;
        }
        interfaceC4871j1.setValue(Boolean.valueOf(z10));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAddFavoritesToLibraryEnabled(boolean isEnabled) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        MediaLibrary.EnumC10496a behavior = isEnabled ? MediaLibrary.EnumC10496a.AddToFavoritesBehaviorAddToLibrary : MediaLibrary.EnumC10496a.AddToFavoritesBehaviorAddToFavoritesPlaylistOnly;
        C19412Y c19412y = C19412Y.f62180a;
        C19981l.m26525g(behavior, "behavior");
        C19412Y.f62180a.getClass();
        C19412Y.m25741j().m25683h(C19412Y.f62168D, Integer.valueOf(behavior.ordinal()));
        this._isAddFavoritesToLibraryEnabled.setValue(Boolean.valueOf(isEnabled));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15095t(mediaLibraryM15114d0, behavior, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAddPlaylistSongsToLibraryEnabled(boolean isEnabled) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        MediaLibrary.EnumC10497b enumC10497b = isEnabled ? MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToLibrary : MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToPlaylistOnly;
        C19412Y.m25747q(enumC10497b);
        this._isAddPlaylistSongsToLibraryEnabled.setValue(Boolean.valueOf(isEnabled));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15096u(mediaLibraryM15114d0, enumC10497b, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setListeningHistoryEnabled(boolean isEnabled) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        MediaPlaybackPreferences.getInstance().setPrivateListeningEnabled(!isEnabled);
        this._isListeningHistoryEnabled.setValue(Boolean.valueOf(isEnabled));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15097v(mediaLibraryM15114d0, isEnabled, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPinsDownloadEnabled(boolean isEnabled) {
        SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(getApplication().getApplicationContext()).m5404c(isEnabled);
        this._isPinsDownloadEnabled.setValue(Boolean.valueOf(isEnabled));
    }

    private final void setSpatialAudioState(DolbyAtmosState state) {
        MediaPlaybackPreferences.getInstance().setDolbyAtmosState(state);
        this._isSpatialAudioEnabled.setValue(Boolean.valueOf(state == DolbyAtmosState.ALWAYS_ON));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit signIn$lambda$28(Throwable th2) {
        boolean z10 = th2 instanceof CancellationException;
        return Unit.f64582a;
    }

    public final void confirmSpatialAudioEnabled() {
        this._isSpatialAudioConfirmShown.setValue(Boolean.FALSE);
        setSpatialAudioState(DolbyAtmosState.ALWAYS_ON);
    }

    public final void dismissSpatialAudioConfirm() {
        this._isSpatialAudioConfirmShown.setValue(Boolean.FALSE);
    }

    public final InterfaceC4899x0<String> getCrossFadeSummary() {
        return this.crossFadeSummary;
    }

    public final C5780Q[] getDownloadCellularOptions() {
        return new C5780Q[]{new C5780Q(0, C2525t.m4033d(this, R.string.settings_download_high_quality, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_download_high_quality_description)), new C5780Q(1, C2525t.m4033d(this, R.string.settings_download_fast_downloads, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_download_fast_downloads_description))};
    }

    public final InterfaceC4899x0<String> getDownloadLocationSummary() {
        return this.downloadLocationSummary;
    }

    public final C5780Q[] getDownloadWifiOptions() {
        return new C5780Q[]{new C5780Q(0, C2525t.m4033d(this, R.string.settings_download_high_quality, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_download_high_quality_description)), new C5780Q(1, C2525t.m4033d(this, R.string.settings_download_fast_downloads, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_download_fast_downloads_description))};
    }

    public final C5780Q[] getLyricsOptions() {
        return new C5780Q[]{new C5780Q(Integer.valueOf(EnumC13614O.LYRICS.ordinal()), C2525t.m4033d(this, R.string.settings_larger_lyrics_option_title, "getString(...)"), null), new C5780Q(Integer.valueOf(EnumC13614O.TRANSLITERATION.ordinal()), C2525t.m4033d(this, R.string.settings_larger_pronunciation_option_title, "getString(...)"), null)};
    }

    public final C5780Q[] getPlaybackCacheOptions() {
        return new C5780Q[]{new C5780Q(0, "0 MB", null), new C5780Q(200, "200 MB", null), new C5780Q(500, "500 MB", null), new C5780Q(Integer.valueOf(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), "1 GB", null), new C5780Q(2000, "2 GB", null), new C5780Q(5000, "5 GB", null)};
    }

    public final List<AbstractC15100b> getPreferenceItems(boolean isOnline, InterfaceC21222a<Unit> onAudioQualityClicked, InterfaceC21222a<Unit> onCrossFadeClick, InterfaceC21222a<Unit> onEqualizerClick, InterfaceC21222a<Unit> onDownloadedMusicClick, InterfaceC21222a<Unit> onDownloadLocationClick, InterfaceC21222a<Unit> onUpdateImagesClick, InterfaceC21222a<Unit> onCellularDataClick, InterfaceC21233l<? super Boolean, Unit> onRestrictionClicked, InterfaceC21238q<? super String, ? super String, ? super String, Unit> onWebLinkClicked, InterfaceC21233l<? super String, Unit> onExternalLinkClicked, InterfaceC21222a<Unit> onDiagnosticsPrivacyClick, InterfaceC21233l<? super Integer, Unit> onThemeSelectionClicked, InterfaceC21222a<Unit> onTransferMusicPreferenceClicked, InterfaceC21222a<Unit> onMotionClick, InterfaceC21233l<? super Integer, Unit> onLyricsSelectionClick, InterfaceC21233l<? super Integer, Unit> onPlaybackCacheClicked, String crossFadeSummary, boolean isSpatialAudioAvailable, boolean isSpatialAudioEnabled, boolean isSpatialAudioDownloadEnabled, String downloadLocationSummary, boolean isListeningHistoryEnabled, boolean isPinsDownloadEnabled, boolean isPinsDownloadRowEnabled, boolean isAddFavoritesToLibraryEnabled, boolean isAddPlaylistSongsToLibraryEnabled, boolean isMediaLibraryReady) {
        ArrayList arrayList;
        AbstractC4310e abstractC4310e;
        SettingsViewModel settingsViewModel = this;
        C19981l.m26525g(onAudioQualityClicked, "onAudioQualityClicked");
        C19981l.m26525g(onCrossFadeClick, "onCrossFadeClick");
        C19981l.m26525g(onEqualizerClick, "onEqualizerClick");
        C19981l.m26525g(onDownloadedMusicClick, "onDownloadedMusicClick");
        C19981l.m26525g(onDownloadLocationClick, "onDownloadLocationClick");
        C19981l.m26525g(onUpdateImagesClick, "onUpdateImagesClick");
        C19981l.m26525g(onCellularDataClick, "onCellularDataClick");
        C19981l.m26525g(onRestrictionClicked, "onRestrictionClicked");
        C19981l.m26525g(onWebLinkClicked, "onWebLinkClicked");
        C19981l.m26525g(onExternalLinkClicked, "onExternalLinkClicked");
        C19981l.m26525g(onDiagnosticsPrivacyClick, "onDiagnosticsPrivacyClick");
        C19981l.m26525g(onThemeSelectionClicked, "onThemeSelectionClicked");
        C19981l.m26525g(onTransferMusicPreferenceClicked, "onTransferMusicPreferenceClicked");
        C19981l.m26525g(onMotionClick, "onMotionClick");
        C19981l.m26525g(onLyricsSelectionClick, "onLyricsSelectionClick");
        C19981l.m26525g(onPlaybackCacheClicked, "onPlaybackCacheClicked");
        C19981l.m26525g(crossFadeSummary, "crossFadeSummary");
        C19981l.m26525g(downloadLocationSummary, "downloadLocationSummary");
        ArrayList arrayList2 = new ArrayList();
        AbstractC4310e value = settingsViewModel._preferencesStateFlow.getValue();
        if (value == null) {
            return C10085x.f36819a;
        }
        if (C0001b.m7g()) {
            arrayList2.add(settingsViewModel.getLibraryCategory(onTransferMusicPreferenceClicked, isAddFavoritesToLibraryEnabled, isAddPlaylistSongsToLibraryEnabled, isMediaLibraryReady));
            arrayList = arrayList2;
            abstractC4310e = value;
            arrayList.add(settingsViewModel.getAudioCategory(onAudioQualityClicked, onCrossFadeClick, onEqualizerClick, crossFadeSummary, isSpatialAudioAvailable, isSpatialAudioEnabled));
            settingsViewModel = this;
            arrayList.add(settingsViewModel.getDownloadsCategory(onDownloadedMusicClick, onDownloadLocationClick, onUpdateImagesClick, downloadLocationSummary, isSpatialAudioAvailable, isSpatialAudioDownloadEnabled, isPinsDownloadEnabled, isPinsDownloadRowEnabled));
            arrayList.add(settingsViewModel.getDataCategory(onCellularDataClick));
            arrayList.add(settingsViewModel.getStreamingCacheCategory(abstractC4310e, onPlaybackCacheClicked));
            arrayList.add(settingsViewModel.getPlaybackHistoryCategory(isListeningHistoryEnabled, isMediaLibraryReady));
            arrayList.add(settingsViewModel.getContentRestrictionsCategory(onRestrictionClicked));
        } else {
            arrayList = arrayList2;
            abstractC4310e = value;
            if (isOnline) {
                arrayList.add(settingsViewModel.getSignedOutAccountPreference());
            }
        }
        arrayList.add(settingsViewModel.getDisplayOptionsCategory(abstractC4310e, onThemeSelectionClicked, onLyricsSelectionClick, onMotionClick));
        arrayList.add(getDiagnosticsCategory$default(settingsViewModel, onDiagnosticsPrivacyClick, false, 2, null));
        if (isOnline) {
            arrayList.add(settingsViewModel.getAboutCategory(onWebLinkClicked, onExternalLinkClicked));
        }
        PackageInfo packageInfo = settingsViewModel.packageInfo;
        C19981l.m26524f(packageInfo, "packageInfo");
        arrayList.add(settingsViewModel.getVersionPreference(packageInfo));
        return arrayList;
    }

    public final InterfaceC4899x0<AbstractC4310e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4864g<Boolean> getSignInFinished() {
        return this.signInFinished;
    }

    public final C5780Q[] getThemeOptions() {
        return new C5780Q[]{new C5780Q(-1, C2525t.m4033d(this, R.string.settings_appearance_theme_system, "getString(...)"), null), new C5780Q(2, C2525t.m4033d(this, R.string.settings_appearance_theme_dark, "getString(...)"), null), new C5780Q(1, C2525t.m4033d(this, R.string.settings_appearance_theme_light, "getString(...)"), null)};
    }

    public final InterfaceC4899x0<Boolean> isAddFavoritesToLibraryEnabled() {
        return this.isAddFavoritesToLibraryEnabled;
    }

    public final InterfaceC4899x0<Boolean> isAddPlaylistSongsToLibraryEnabled() {
        return this.isAddPlaylistSongsToLibraryEnabled;
    }

    public final InterfaceC4899x0<Boolean> isListeningHistoryEnabled() {
        return this.isListeningHistoryEnabled;
    }

    public final InterfaceC4899x0<Boolean> isMediaLibraryReady() {
        return this.isMediaLibraryReady;
    }

    public final InterfaceC4899x0<Boolean> isPinsDownloadEnabled() {
        return this.isPinsDownloadEnabled;
    }

    public final InterfaceC4899x0<Boolean> isPinsDownloadRowEnabled() {
        return this.isPinsDownloadRowEnabled;
    }

    public final InterfaceC4899x0<Boolean> isSpatialAudioAvailable() {
        return this.isSpatialAudioAvailable;
    }

    public final InterfaceC4899x0<Boolean> isSpatialAudioConfirmShown() {
        return this.isSpatialAudioConfirmShown;
    }

    public final InterfaceC4899x0<Boolean> isSpatialAudioDownloadEnabled() {
        return this.isSpatialAudioDownloadEnabled;
    }

    public final InterfaceC4899x0<Boolean> isSpatialAudioEnabled() {
        return this.isSpatialAudioEnabled;
    }

    public final void notifyLifecycleStarted(boolean isStarted) {
        this.isLifecycleStarted.setValue(Boolean.valueOf(isStarted));
        if (isStarted) {
            this._crossFadeSummary.setValue(readCrossFadeSummary());
            this._isSpatialAudioAvailable.setValue(Boolean.valueOf(readSpatialAudioAvailable()));
            this._isSpatialAudioEnabled.setValue(Boolean.valueOf(readSpatialAudioEnabled()));
            this._isListeningHistoryEnabled.setValue(Boolean.valueOf(readListeningHistoryEnabled()));
            this._isPinsDownloadEnabled.setValue(Boolean.valueOf(readPinsDownloadEnabled()));
            boolean z10 = false;
            if (!this._isMediaLibraryReady.getValue().booleanValue()) {
                InterfaceC4871j0<Boolean> interfaceC4871j0 = this._isMediaLibraryReady;
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                interfaceC4871j0.setValue(Boolean.valueOf(mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady()));
            }
            if (!this._isPinsDownloadRowEnabled.getValue().booleanValue()) {
                C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15093r(null), 3);
            }
            if (this._isMediaLibraryReady.getValue().booleanValue()) {
                return;
            }
            InterfaceC4871j0<Boolean> interfaceC4871j1 = this._isMediaLibraryReady;
            MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
            if (mediaLibraryM15114d1 != null && ((C10503a) mediaLibraryM15114d1).isReady()) {
                z10 = true;
            }
            interfaceC4871j1.setValue(Boolean.valueOf(z10));
        }
    }

    public final void signIn() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15098w(null), 3).mo6129G(new C0662J(2));
    }
}
