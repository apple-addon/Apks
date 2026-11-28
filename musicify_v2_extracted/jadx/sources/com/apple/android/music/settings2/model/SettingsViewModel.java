package com.apple.android.music.settings2.model;

import F9.j;
import H.C1151a;
import I.g1;
import J3.C1344j;
import J3.C1362t;
import N5.B;
import Nj.C1699g;
import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.N;
import Sa.Q;
import Sa.Z;
import Sa.a0;
import Sa.b0;
import T4.C2357g;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.O;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.apple.android.music.utils.C4156j0;
import com.apple.android.music.utils.P0;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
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
import kotlin.jvm.internal.C5267k;
import p042bi.x;
import p202ja.C5104a0;
import p202ja.C5107c;
import p202ja.C5120i0;
import p202ja.C5143u0;
import p202ja.E0;
import p202ja.J;
import p202ja.L0;
import p202ja.Y;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 ¤\u00012\u00020\u0001:\u0002¥\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J³\u0003\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00112 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\t0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020\u00142\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020\u00062\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b1\u00100J\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b2\u00100J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b3\u00100J\u0013\u00104\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b4\u00100J\r\u00105\u001a\u00020\t¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\t¢\u0006\u0004\b:\u00106J\r\u0010;\u001a\u00020\t¢\u0006\u0004\b;\u00106J\u0017\u0010>\u001a\u00020*2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J+\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\bC\u0010DJ#\u0010E\u001a\u00020B2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\bE\u0010FJ\u001d\u0010G\u001a\u00020B2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\bG\u0010HJM\u0010I\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\bI\u0010JJ'\u0010L\u001a\u00020B2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010K\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u0010MJE\u0010N\u001a\u00020B2 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\t0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0014H\u0002¢\u0006\u0004\bP\u0010QJ5\u0010R\u001a\u00020B2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\bR\u0010SJQ\u0010T\u001a\u00020B2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\bT\u0010UJa\u0010V\u001a\u00020B2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\bV\u0010WJ\u001d\u0010X\u001a\u00020B2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\bX\u0010HJ+\u0010Z\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\bZ\u0010DJ\u001f\u0010[\u001a\u00020B2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020BH\u0002¢\u0006\u0004\b`\u0010aJ=\u0010f\u001a\u00020\u00142\f\u0010b\u001a\b\u0012\u0004\u0012\u00020.0-2\b\u0010A\u001a\u0004\u0018\u00010@2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00180c2\u0006\u0010e\u001a\u00020\u0018H\u0002¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0006H\u0002¢\u0006\u0004\bh\u0010iJ\u0017\u0010j\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bj\u00109J\u0017\u0010k\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bk\u00109J\u0017\u0010l\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bl\u00109J\u0010\u0010m\u001a\u00020\tH\u0082@¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\u0006H\u0002¢\u0006\u0004\bo\u0010iJ\u0017\u0010p\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bp\u00109J\u000f\u0010q\u001a\u00020\u0006H\u0002¢\u0006\u0004\bq\u0010iJ\u000f\u0010r\u001a\u00020\u0006H\u0002¢\u0006\u0004\br\u0010iJ\u0017\u0010s\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\bs\u00109J\u0017\u0010v\u001a\u00020\t2\u0006\u0010u\u001a\u00020tH\u0002¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u0014H\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\u0014H\u0002¢\u0006\u0004\b{\u0010QR\u0018\u0010}\u001a\u00020|8\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001e\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001e\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R#\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R \u0010\u008c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0083\u0001R%\u0010\u008e\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001e\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0083\u0001R \u0010(\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b(\u0010\u008f\u0001\u001a\u0005\b(\u0010\u0091\u0001R\u001e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0083\u0001R\u001e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0083\u0001R!\u0010\u001e\u001a\t\u0012\u0004\u0012\u00020\u00140\u008d\u00018\u0006¢\u0006\u000f\n\u0005\b\u001e\u0010\u008f\u0001\u001a\u0006\b\u0095\u0001\u0010\u0091\u0001R\u001e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0083\u0001R!\u0010\"\u001a\t\u0012\u0004\u0012\u00020\u00140\u008d\u00018\u0006¢\u0006\u000f\n\u0005\b\"\u0010\u008f\u0001\u001a\u0006\b\u0097\u0001\u0010\u0091\u0001R\u001e\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0083\u0001R \u0010\u001f\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010\u008f\u0001\u001a\u0005\b\u001f\u0010\u0091\u0001R\u001e\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0083\u0001R \u0010 \u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b \u0010\u008f\u0001\u001a\u0005\b \u0010\u0091\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0083\u0001R#\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u008f\u0001\u001a\u0006\b\u009b\u0001\u0010\u0091\u0001R\u001e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0083\u0001R \u0010!\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b!\u0010\u008f\u0001\u001a\u0005\b!\u0010\u0091\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0083\u0001R \u0010#\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b#\u0010\u008f\u0001\u001a\u0005\b#\u0010\u0091\u0001R\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0083\u0001R \u0010$\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b$\u0010\u008f\u0001\u001a\u0005\b$\u0010\u0091\u0001R\u001e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0083\u0001R \u0010%\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b%\u0010\u008f\u0001\u001a\u0005\b%\u0010\u0091\u0001R\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u0083\u0001R \u0010&\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b&\u0010\u008f\u0001\u001a\u0005\b&\u0010\u0091\u0001R\u001e\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010\u0083\u0001R \u0010'\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006¢\u0006\u000e\n\u0005\b'\u0010\u008f\u0001\u001a\u0005\b'\u0010\u0091\u0001R\u001e\u0010=\u001a\u000b ¢\u0001*\u0004\u0018\u00010<0<8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010£\u0001¨\u0006¦\u0001"}, d2 = {"Lcom/apple/android/music/settings2/model/SettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "isOnline", "Lkotlin/Function0;", "", "onAudioQualityClicked", "onCrossFadeClick", "onEqualizerClick", "onDownloadedMusicClick", "onDownloadLocationClick", "onUpdateImagesClick", "onCellularDataClick", "Lkotlin/Function1;", "onRestrictionClicked", "Lkotlin/Function3;", "", "onWebLinkClicked", "onExternalLinkClicked", "onDiagnosticsPrivacyClick", "", "onThemeSelectionClicked", "onTransferMusicPreferenceClicked", "onMotionClick", "onLyricsSelectionClick", "onPlaybackCacheClicked", "crossFadeSummary", "isSpatialAudioAvailable", "isSpatialAudioEnabled", "isSpatialAudioDownloadEnabled", "downloadLocationSummary", "isListeningHistoryEnabled", "isPinsDownloadEnabled", "isPinsDownloadRowEnabled", "isAddFavoritesToLibraryEnabled", "isAddPlaylistSongsToLibraryEnabled", "isMediaLibraryReady", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/l;Loi/a;Loi/l;Loi/a;Loi/a;Loi/l;Loi/l;Ljava/lang/String;ZZZLjava/lang/String;ZZZZZZ)Ljava/util/List;", "", "LSa/Q;", "getThemeOptions", "()[LSa/Q;", "getLyricsOptions", "getDownloadCellularOptions", "getDownloadWifiOptions", "getPlaybackCacheOptions", "signIn", "()V", "isStarted", "notifyLifecycleStarted", "(Z)V", "confirmSpatialAudioEnabled", "dismissSpatialAudioConfirm", "Landroid/content/pm/PackageInfo;", "packageInfo", "getVersionPreference", "(Landroid/content/pm/PackageInfo;)Lcom/apple/android/music/settings2/model/b;", "LO2/e;", "preferences", "Lcom/apple/android/music/settings2/model/b$a;", "getAppearanceThemePreferencesCategory", "(LO2/e;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "getContentRestrictionsCategory", "(Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "getPrivacyCategory", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getDisplayOptionsCategory", "(LO2/e;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "showDebugSettings", "getDiagnosticsCategory", "(Loi/a;Z)Lcom/apple/android/music/settings2/model/b$a;", "getAboutCategory", "(Loi/q;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "getTermsAndConditionsLink", "()Ljava/lang/String;", "getLibraryCategory", "(Loi/a;ZZZ)Lcom/apple/android/music/settings2/model/b$a;", "getAudioCategory", "(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZ)Lcom/apple/android/music/settings2/model/b$a;", "getDownloadsCategory", "(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZZZ)Lcom/apple/android/music/settings2/model/b$a;", "getDataCategory", "onClick", "getStreamingCacheCategory", "getPlaybackHistoryCategory", "(ZZ)Lcom/apple/android/music/settings2/model/b$a;", "isEnabled", "listeningHistorySummary", "(Z)Ljava/lang/String;", "getSignedOutAccountPreference", "()Lcom/apple/android/music/settings2/model/b$a;", "options", "LO2/e$a;", "preference", "defaultValue", "getDisplayValueForOptions", "([LSa/Q;LO2/e;LO2/e$a;I)Ljava/lang/String;", "readListeningHistoryEnabled", "()Z", "setListeningHistoryEnabled", "setAddFavoritesToLibraryEnabled", "setAddPlaylistSongsToLibraryEnabled", "refreshPinsDownloadRowEnabled", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPinsDownloadEnabled", "setPinsDownloadEnabled", "readSpatialAudioAvailable", "readSpatialAudioEnabled", "onSpatialAudioToggled", "Lcom/apple/android/music/playback/model/DolbyAtmosState;", "state", "setSpatialAudioState", "(Lcom/apple/android/music/playback/model/DolbyAtmosState;)V", "storedLocation", "downloadLocationDisplayName", "(Ljava/lang/String;)Ljava/lang/String;", "readCrossFadeSummary", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "isLifecycleStarted", "LQj/j0;", "LPj/h;", "_signInFinished", "LPj/h;", "LQj/g;", "signInFinished", "LQj/g;", "getSignInFinished", "()LQj/g;", "_preferencesStateFlow", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "_isMediaLibraryReady", "isLoggedIn", "_crossFadeSummary", "getCrossFadeSummary", "_downloadLocationSummary", "getDownloadLocationSummary", "_isSpatialAudioAvailable", "_isSpatialAudioEnabled", "_isSpatialAudioConfirmShown", "isSpatialAudioConfirmShown", "_isSpatialAudioDownloadEnabled", "_isListeningHistoryEnabled", "_isPinsDownloadEnabled", "_isPinsDownloadRowEnabled", "_isAddFavoritesToLibraryEnabled", "_isAddPlaylistSongsToLibraryEnabled", "kotlin.jvm.PlatformType", "Landroid/content/pm/PackageInfo;", "Companion", "j", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "SettingsViewModel";
    private final j0<String> _crossFadeSummary;
    private final j0<String> _downloadLocationSummary;
    private final j0<Boolean> _isAddFavoritesToLibraryEnabled;
    private final j0<Boolean> _isAddPlaylistSongsToLibraryEnabled;
    private final j0<Boolean> _isListeningHistoryEnabled;
    private final j0<Boolean> _isMediaLibraryReady;
    private final j0<Boolean> _isPinsDownloadEnabled;
    private final j0<Boolean> _isPinsDownloadRowEnabled;
    private final j0<Boolean> _isSpatialAudioAvailable;
    private final j0<Boolean> _isSpatialAudioConfirmShown;
    private final j0<Boolean> _isSpatialAudioDownloadEnabled;
    private final j0<Boolean> _isSpatialAudioEnabled;
    private final j0<O2.e> _preferencesStateFlow;
    private final Pj.h<Boolean> _signInFinished;
    private final x0<String> crossFadeSummary;
    private final x0<String> downloadLocationSummary;
    private final x0<Boolean> isAddFavoritesToLibraryEnabled;
    private final x0<Boolean> isAddPlaylistSongsToLibraryEnabled;
    private final j0<Boolean> isLifecycleStarted;
    private final x0<Boolean> isListeningHistoryEnabled;
    private final j0<Boolean> isLoggedIn;
    private final x0<Boolean> isMediaLibraryReady;
    private final x0<Boolean> isPinsDownloadEnabled;
    private final x0<Boolean> isPinsDownloadRowEnabled;
    private final x0<Boolean> isSpatialAudioAvailable;
    private final x0<Boolean> isSpatialAudioConfirmShown;
    private final x0<Boolean> isSpatialAudioDownloadEnabled;
    private final x0<Boolean> isSpatialAudioEnabled;
    private final PackageInfo packageInfo;
    private final x0<O2.e> preferencesStateFlow;
    private final E0 settingsManager;
    private final InterfaceC1832g<Boolean> signInFinished;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$1", f = "SettingsViewModel.kt", l = {BR.isActionDisabled}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49876a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0597a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SettingsViewModel f49878a;

            public C0597a(SettingsViewModel settingsViewModel) {
                this.f49878a = settingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f49878a._preferencesStateFlow.emit((O2.e) obj, continuation);
                return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49876a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                SettingsViewModel settingsViewModel = SettingsViewModel.this;
                InterfaceC1832g<O2.e> data = settingsViewModel.getSettingsManager().f60418a.getData();
                C0597a c0597a = new C0597a(settingsViewModel);
                this.f49876a = 1;
                if (data.collect(c0597a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$2", f = "SettingsViewModel.kt", l = {BR.isCollaborative}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49879a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SettingsViewModel f49881a;

            public a(SettingsViewModel settingsViewModel) {
                this.f49881a = settingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                SettingsViewModel settingsViewModel = this.f49881a;
                settingsViewModel._downloadLocationSummary.setValue(settingsViewModel.downloadLocationDisplayName((String) obj));
                return Unit.f62964a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49879a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                J.f60481a.getClass();
                InterfaceC1832g interfaceC1832gO = Q0.o(J.g().c(J.f60482b, J.f60483c));
                a aVar2 = new a(SettingsViewModel.this);
                this.f49879a = 1;
                if (interfaceC1832gO.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$3", f = "SettingsViewModel.kt", l = {BR.isLast}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49882a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<T> f49884a = new a<>();

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaPlaybackPreferences.getInstance().setAssetCacheSize(((long) ((Number) obj).intValue()) * 1048576);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<Integer> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1832g f49885a;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f49886a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$c$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$3$invokeSuspend$$inlined$map$1$2", f = "SettingsViewModel.kt", l = {50}, m = "emit")
                public static final class C0598a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f49887a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f49888b;

                    public C0598a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f49887a = obj;
                        this.f49888b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC1833h interfaceC1833h) {
                    this.f49886a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0598a c0598a;
                    if (continuation instanceof C0598a) {
                        c0598a = (C0598a) continuation;
                        int i10 = c0598a.f49888b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0598a.f49888b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0598a = new C0598a(continuation);
                        }
                    } else {
                        c0598a = new C0598a(continuation);
                    }
                    Object obj2 = c0598a.f49887a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0598a.f49888b;
                    if (i11 == 0) {
                        p020ai.r.b(obj2);
                        O2.e eVar = (O2.e) obj;
                        int iIntValue = 200;
                        try {
                            C5143u0.f60961a.getClass();
                            Integer num = (Integer) eVar.c(C5143u0.f60975p);
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                        } catch (ClassCastException unused) {
                        }
                        Integer num2 = new Integer(iIntValue);
                        c0598a.f49888b = 1;
                        if (this.f49886a.emit(num2, c0598a) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(InterfaceC1832g interfaceC1832g) {
                this.f49885a = interfaceC1832g;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super Integer> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f49885a.collect(new a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49882a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1832g interfaceC1832gO = Q0.o(new b(SettingsViewModel.this.getSettingsManager().f60418a.getData()));
                InterfaceC1833h interfaceC1833h = a.f49884a;
                this.f49882a = 1;
                if (interfaceC1832gO.collect(interfaceC1833h, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$4", f = "SettingsViewModel.kt", l = {BR.isPronunciationRtl}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49890a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<T> f49892a = new a<>();

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaPlaybackPreferences.getInstance().setVolumeNormalizationEnabled(((Boolean) obj).booleanValue());
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1832g f49893a;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f49894a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SettingsViewModel$d$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$4$invokeSuspend$$inlined$map$1$2", f = "SettingsViewModel.kt", l = {50}, m = "emit")
                public static final class C0599a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f49895a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f49896b;

                    public C0599a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f49895a = obj;
                        this.f49896b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC1833h interfaceC1833h) {
                    this.f49894a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0599a c0599a;
                    if (continuation instanceof C0599a) {
                        c0599a = (C0599a) continuation;
                        int i10 = c0599a.f49896b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0599a.f49896b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0599a = new C0599a(continuation);
                        }
                    } else {
                        c0599a = new C0599a(continuation);
                    }
                    Object obj2 = c0599a.f49895a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0599a.f49896b;
                    if (i11 == 0) {
                        p020ai.r.b(obj2);
                        C5143u0.f60961a.getClass();
                        Boolean bool = (Boolean) ((O2.e) obj).c(C5143u0.f60970j);
                        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
                        c0599a.f49896b = 1;
                        if (this.f49894a.emit(boolValueOf, c0599a) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(InterfaceC1832g interfaceC1832g) {
                this.f49893a = interfaceC1832g;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super Boolean> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f49893a.collect(new a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49890a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1832g interfaceC1832gO = Q0.o(new b(SettingsViewModel.this.getSettingsManager().f60418a.getData()));
                InterfaceC1833h interfaceC1833h = a.f49892a;
                this.f49890a = 1;
                if (interfaceC1832gO.collect(interfaceC1833h, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$5$1", f = "SettingsViewModel.kt", l = {BR.isUsedInSwipingLists}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary f49899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SettingsViewModel f49900c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Dh.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<T> f49901a = new a<>();

            @Override // Dh.h
            public final boolean test(Object obj) {
                MediaLibrary.MediaLibraryState it = (MediaLibrary.MediaLibraryState) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it == MediaLibrary.MediaLibraryState.INITIALIZED;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MediaLibrary mediaLibrary, SettingsViewModel settingsViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f49899b = mediaLibrary;
            this.f49900c = settingsViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f49899b, this.f49900c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49898a;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    Kh.h hVar = new Kh.h(this.f49899b.f().f(a.f49901a));
                    this.f49898a = 1;
                    if (P0.a(hVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                this.f49900c._isMediaLibraryReady.setValue(Boolean.TRUE);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = SettingsViewModel.TAG;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$6", f = "SettingsViewModel.kt", l = {BR.maskResource}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49902a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SettingsViewModel f49904a;

            public a(SettingsViewModel settingsViewModel) {
                this.f49904a = settingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                Object objRefreshPinsDownloadRowEnabled = this.f49904a.refreshPinsDownloadRowEnabled(continuation);
                return objRefreshPinsDownloadRowEnabled == p129fi.a.COROUTINE_SUSPENDED ? objRefreshPinsDownloadRowEnabled : Unit.f62964a;
            }
        }

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49902a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                SettingsViewModel settingsViewModel = SettingsViewModel.this;
                j0 j0Var = settingsViewModel._isMediaLibraryReady;
                a aVar2 = new a(settingsViewModel);
                this.f49902a = 1;
                if (j0Var.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$7", f = "SettingsViewModel.kt", l = {BR.menuItem}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49905a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SettingsViewModel f49907a;

            public a(SettingsViewModel settingsViewModel) {
                this.f49907a = settingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f49907a._isSpatialAudioDownloadEnabled.setValue(bool);
                return Unit.f62964a;
            }
        }

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49905a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C5143u0.f60961a.getClass();
                InterfaceC1832g interfaceC1832gO = Q0.o(C5143u0.j().c(C5143u0.f60962b, Boolean.FALSE));
                a aVar2 = new a(SettingsViewModel.this);
                this.f49905a = 1;
                if (interfaceC1832gO.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$8", f = "SettingsViewModel.kt", l = {BR.monthTextColor}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49908a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SettingsViewModel f49910a;

            public a(SettingsViewModel settingsViewModel) {
                this.f49910a = settingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f49910a._isAddPlaylistSongsToLibraryEnabled.setValue(Boolean.valueOf(((MediaLibrary.b) obj) == MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary));
                return Unit.f62964a;
            }
        }

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49908a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Y y10 = Y.f60604a;
                y10.getClass();
                InterfaceC1832g interfaceC1832gO = Q0.o(new C5104a0(Y.j().c(Y.f60590B, Integer.valueOf(Y.f60591C.ordinal())), y10));
                a aVar2 = new a(SettingsViewModel.this);
                this.f49908a = 1;
                if (interfaceC1832gO.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$9", f = "SettingsViewModel.kt", l = {BR.nrPlayShareParticipantsText}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49911a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SettingsViewModel f49913a;

            public a(SettingsViewModel settingsViewModel) {
                this.f49913a = settingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f49913a._isAddFavoritesToLibraryEnabled.setValue(Boolean.valueOf(((MediaLibrary.a) obj) == MediaLibrary.a.AddToFavoritesBehaviorAddToLibrary));
                return Unit.f62964a;
            }
        }

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new i(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49911a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Y.f60604a.getClass();
                InterfaceC1832g interfaceC1832gO = Q0.o(new C2357g(Y.j().c(Y.f60592D, Integer.valueOf(Y.f60593E.ordinal())), 1));
                a aVar2 = new a(SettingsViewModel.this);
                this.f49911a = 1;
                if (interfaceC1832gO.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class k extends C5267k implements p308oi.l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).onSpatialAudioToggled(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class l extends C5267k implements p308oi.l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            bool2.getClass();
            C5143u0.f60961a.getClass();
            C5143u0.j().h(C5143u0.f60962b, bool2);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class m extends C5267k implements p308oi.l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).setPinsDownloadEnabled(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class n extends C5267k implements p308oi.l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).setAddPlaylistSongsToLibraryEnabled(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class o extends C5267k implements p308oi.l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).setAddFavoritesToLibraryEnabled(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class p extends C5267k implements p308oi.l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((SettingsViewModel) this.receiver).setListeningHistoryEnabled(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$getSignedOutAccountPreference$1$1", f = "SettingsViewModel.kt", l = {1049, 1050}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49914a;

        public q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new q(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
        
            if (r1.I(r5, r4) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49914a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r5)
                goto L40
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                p020ai.r.b(r5)
                goto L2c
            L1c:
                p020ai.r.b(r5)
                X6.e r5 = X6.e.f25863a
                r4.f49914a = r3
                r1 = 0
                r3 = 3
                java.lang.Object r5 = X6.e.c(r5, r1, r4, r3)
                if (r5 != r0) goto L2c
                goto L3f
            L2c:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                r5.booleanValue()
                com.apple.android.music.settings2.model.SettingsViewModel r1 = com.apple.android.music.settings2.model.SettingsViewModel.this
                Pj.h r1 = com.apple.android.music.settings2.model.SettingsViewModel.access$get_signInFinished$p(r1)
                r4.f49914a = r2
                java.lang.Object r4 = r1.I(r5, r4)
                if (r4 != r0) goto L40
            L3f:
                return r0
            L40:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.SettingsViewModel.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$notifyLifecycleStarted$1", f = "SettingsViewModel.kt", l = {1109}, m = "invokeSuspend")
    public static final class r extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49916a;

        public r(Continuation<? super r> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new r(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49916a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f49916a = 1;
                if (SettingsViewModel.this.refreshPinsDownloadRowEnabled(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel", f = "SettingsViewModel.kt", l = {1217}, m = "refreshPinsDownloadRowEnabled")
    public static final class s extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j0 f49918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49919b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49921d;

        public s(Continuation<? super s> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49919b = obj;
            this.f49921d |= Integer.MIN_VALUE;
            return SettingsViewModel.this.refreshPinsDownloadRowEnabled(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$setAddFavoritesToLibraryEnabled$1", f = "SettingsViewModel.kt", l = {1176}, m = "invokeSuspend")
    public static final class t extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary f49923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary.a f49924c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(MediaLibrary mediaLibrary, MediaLibrary.a aVar, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f49923b = mediaLibrary;
            this.f49924c = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new t(this.f49923b, this.f49924c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((t) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49922a;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    p522zh.m<com.apple.android.medialibrary.results.c> mVarB = this.f49923b.B(this.f49924c);
                    this.f49922a = 1;
                    obj = P0.a(mVarB, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                kotlin.jvm.internal.l.d(obj);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = SettingsViewModel.TAG;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$setAddPlaylistSongsToLibraryEnabled$1", f = "SettingsViewModel.kt", l = {1206}, m = "invokeSuspend")
    public static final class u extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary f49926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary.b f49927c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(MediaLibrary mediaLibrary, MediaLibrary.b bVar, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f49926b = mediaLibrary;
            this.f49927c = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new u(this.f49926b, this.f49927c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((u) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49925a;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    p522zh.m<com.apple.android.medialibrary.results.c> mVarI = this.f49926b.I(this.f49927c);
                    this.f49925a = 1;
                    obj = P0.a(mVarI, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                kotlin.jvm.internal.l.d(obj);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = SettingsViewModel.TAG;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$setListeningHistoryEnabled$1", f = "SettingsViewModel.kt", l = {1141}, m = "invokeSuspend")
    public static final class v extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary f49929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f49930c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(MediaLibrary mediaLibrary, boolean z10, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f49929b = mediaLibrary;
            this.f49930c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new v(this.f49929b, this.f49930c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49928a;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    p522zh.m<SVMediaError> mVarO = this.f49929b.o(!this.f49930c);
                    this.f49928a = 1;
                    obj = P0.a(mVarO, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                kotlin.jvm.internal.l.d(obj);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = SettingsViewModel.TAG;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$signIn$1", f = "SettingsViewModel.kt", l = {1066, 1068}, m = "invokeSuspend")
    public static final class w extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f49931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f49932b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.SettingsViewModel$signIn$1$1", f = "SettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f49934a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f49934a = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                return Boolean.valueOf(this.f49934a);
            }
        }

        public w(Continuation<? super w> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new w(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49932b;
            SettingsViewModel settingsViewModel = SettingsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                String unused = SettingsViewModel.TAG;
                X6.e eVar = X6.e.f25863a;
                this.f49932b = 1;
                obj = X6.e.c(eVar, null, this, 3);
                if (obj != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                p020ai.r.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.f49931a;
                p020ai.r.b(obj);
            }
            settingsViewModel.isLoggedIn.setValue(Boolean.valueOf(z10));
            return Unit.f62964a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            j0 j0Var = settingsViewModel.isLifecycleStarted;
            a aVar2 = new a(2, null);
            this.f49931a = zBooleanValue;
            this.f49932b = 2;
            if (Q0.y(j0Var, aVar2, this) != aVar) {
                z10 = zBooleanValue;
                settingsViewModel.isLoggedIn.setValue(Boolean.valueOf(z10));
                return Unit.f62964a;
            }
            return aVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        Boolean bool = Boolean.TRUE;
        this.isLifecycleStarted = z0.a(bool);
        Pj.c cVarA = Pj.k.a(-2, 6, null);
        this._signInFinished = cVarA;
        this.signInFinished = Q0.D(cVarA);
        y0 y0VarA = z0.a(null);
        this._preferencesStateFlow = y0VarA;
        this.preferencesStateFlow = Q0.f(y0VarA);
        Boolean bool2 = Boolean.FALSE;
        y0 y0VarA2 = z0.a(bool2);
        this._isMediaLibraryReady = y0VarA2;
        this.isMediaLibraryReady = Q0.f(y0VarA2);
        this.isLoggedIn = z0.a(Boolean.valueOf(D1.v.e().a().isLoggedIn()));
        y0 y0VarA3 = z0.a(readCrossFadeSummary());
        this._crossFadeSummary = y0VarA3;
        this.crossFadeSummary = Q0.f(y0VarA3);
        y0 y0VarA4 = z0.a("");
        this._downloadLocationSummary = y0VarA4;
        this.downloadLocationSummary = Q0.f(y0VarA4);
        y0 y0VarA5 = z0.a(Boolean.valueOf(readSpatialAudioAvailable()));
        this._isSpatialAudioAvailable = y0VarA5;
        this.isSpatialAudioAvailable = Q0.f(y0VarA5);
        y0 y0VarA6 = z0.a(Boolean.valueOf(readSpatialAudioEnabled()));
        this._isSpatialAudioEnabled = y0VarA6;
        this.isSpatialAudioEnabled = Q0.f(y0VarA6);
        y0 y0VarA7 = z0.a(bool2);
        this._isSpatialAudioConfirmShown = y0VarA7;
        this.isSpatialAudioConfirmShown = Q0.f(y0VarA7);
        y0 y0VarA8 = z0.a(bool2);
        this._isSpatialAudioDownloadEnabled = y0VarA8;
        this.isSpatialAudioDownloadEnabled = Q0.f(y0VarA8);
        y0 y0VarA9 = z0.a(Boolean.valueOf(readListeningHistoryEnabled()));
        this._isListeningHistoryEnabled = y0VarA9;
        this.isListeningHistoryEnabled = Q0.f(y0VarA9);
        y0 y0VarA10 = z0.a(Boolean.valueOf(readPinsDownloadEnabled()));
        this._isPinsDownloadEnabled = y0VarA10;
        this.isPinsDownloadEnabled = Q0.f(y0VarA10);
        y0 y0VarA11 = z0.a(bool2);
        this._isPinsDownloadRowEnabled = y0VarA11;
        this.isPinsDownloadRowEnabled = Q0.f(y0VarA11);
        y0 y0VarA12 = z0.a(bool2);
        this._isAddFavoritesToLibraryEnabled = y0VarA12;
        this.isAddFavoritesToLibraryEnabled = Q0.f(y0VarA12);
        y0 y0VarA13 = z0.a(bool2);
        this._isAddPlaylistSongsToLibraryEnabled = y0VarA13;
        this.isAddPlaylistSongsToLibraryEnabled = Q0.f(y0VarA13);
        C1699g.c(c0.a(this), null, null, new a(null), 3);
        C1699g.c(c0.a(this), null, null, new b(null), 3);
        C1699g.c(c0.a(this), null, null, new c(null), 3);
        C1699g.c(c0.a(this), null, null, new d(null), 3);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            if (((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                y0VarA2.j(null, bool);
            } else {
                C1699g.c(c0.a(this), null, null, new e(mediaLibraryD0, this, null), 3);
            }
        }
        C1699g.c(c0.a(this), null, null, new f(null), 3);
        C1699g.c(c0.a(this), null, null, new g(null), 3);
        C1699g.c(c0.a(this), null, null, new h(null), 3);
        C1699g.c(c0.a(this), null, null, new i(null), 3);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.packageInfo = AppleMusicApplication.a.c().getPackageManager().getPackageInfo(AppleMusicApplication.a.c().getPackageName(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String downloadLocationDisplayName(String storedLocation) {
        Resources resources = getApplication().getApplicationContext().getResources();
        String[] stringArray = resources.getStringArray(R.array.download_locations_values);
        kotlin.jvm.internal.l.f(stringArray, "getStringArray(...)");
        int iY = p042bi.n.Y(stringArray, storedLocation);
        String[] stringArray2 = resources.getStringArray(R.array.download_locations);
        kotlin.jvm.internal.l.f(stringArray2, "getStringArray(...)");
        String str = (String) p042bi.n.W(iY, stringArray2);
        return str == null ? "" : str;
    }

    private final com.apple.android.music.settings2.model.b.a getAboutCategory(p308oi.q<? super String, ? super String, ? super String, Unit> onWebLinkClicked, p308oi.l<? super String, Unit> onExternalLinkClicked) {
        return new com.apple.android.music.settings2.model.b.a(C1362t.d(this, R.string.about, "getString(...)"), p042bi.o.t(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.login_button_about, "getString(...)"), null, false, null, null, new Sa.Y(onWebLinkClicked, this, 0), 382), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.terms_and_conditions, "getString(...)"), null, false, null, null, new Z(onWebLinkClicked, this, 0), 382), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.acknowledgements, "getString(...)"), null, false, null, null, new a0(onWebLinkClicked, 0, this), 382), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.feedback_cta, "getString(...)"), null, false, null, null, new b0(onWebLinkClicked, 0, this), 382), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.get_support, "getString(...)"), null, false, null, null, new Sa.c0(onExternalLinkClicked, 0, this), BR.isShowOffYourPlaylistMode)), null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$18(p308oi.q qVar, SettingsViewModel settingsViewModel) {
        qVar.invoke(C1362t.d(settingsViewModel, R.string.music_and_privacy_title, "getString(...)"), C1362t.d(settingsViewModel, R.string.privacy_link_music, "getString(...)"), null);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$19(p308oi.q qVar, SettingsViewModel settingsViewModel) {
        qVar.invoke(C1362t.d(settingsViewModel, R.string.terms_and_conditions, "getString(...)"), settingsViewModel.getTermsAndConditionsLink(), null);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$20(p308oi.q qVar, SettingsViewModel settingsViewModel) {
        qVar.invoke(C1362t.d(settingsViewModel, R.string.acknowledgements, "getString(...)"), C1362t.d(settingsViewModel, R.string.settings_about_acknowledgements_link, "getString(...)"), null);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$21(p308oi.q qVar, SettingsViewModel settingsViewModel) {
        qVar.invoke(C1362t.d(settingsViewModel, R.string.feedback_cta, "getString(...)"), C1362t.d(settingsViewModel, R.string.feedback_link_music, "getString(...)"), C4156j0.a());
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getAboutCategory$lambda$22(p308oi.l lVar, SettingsViewModel settingsViewModel) {
        String string = settingsViewModel.getApplication().getApplicationContext().getString(R.string.get_support_url);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        lVar.invoke(string);
        return Unit.f62964a;
    }

    private final com.apple.android.music.settings2.model.b.a getAppearanceThemePreferencesCategory(O2.e preferences, p308oi.l<? super Integer, Unit> onThemeSelectionClicked) {
        return new com.apple.android.music.settings2.model.b.a(null, Bd.c.l(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.settings_appearance_theme, "getString(...)"), null, false, null, null, new Rb.k(2), 510)), null, 59);
    }

    private final com.apple.android.music.settings2.model.b.a getAudioCategory(p308oi.a<Unit> onAudioQualityClicked, p308oi.a<Unit> onCrossFadeClick, p308oi.a<Unit> onEqualizerClick, String crossFadeSummary, boolean isSpatialAudioAvailable, boolean isSpatialAudioEnabled) {
        String strD = C1362t.d(this, R.string.settings_audio_category_title, "getString(...)");
        com.apple.android.music.settings2.model.b.AbstractC0601b.e eVar = isSpatialAudioAvailable ? new com.apple.android.music.settings2.model.b.AbstractC0601b.e(isSpatialAudioEnabled, C1362t.d(this, R.string.settings_dolby_atmos_preference_title, "getString(...)"), null, false, new k(1, this, SettingsViewModel.class, "onSpatialAudioToggled", "onSpatialAudioToggled(Z)V", 0), 12) : null;
        com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b c0602b = new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.settings_audio_quality_preference_title, "getString(...)"), null, false, null, null, onAudioQualityClicked, 382);
        com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b c0602b2 = new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.setting_enable_crossfade_title, "getString(...)"), crossFadeSummary, false, null, null, onCrossFadeClick, BR.sharedPlaylist);
        com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b c0602b3 = new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.equalizer, "getString(...)"), getApplication().getApplicationContext().getString(R.string.equalizer_description), false, null, null, onEqualizerClick, BR.sharedPlaylist);
        String strD2 = C1362t.d(this, R.string.settings_sound_check, "getString(...)");
        String string = getApplication().getApplicationContext().getString(R.string.settings_sound_check_summary);
        C5143u0.f60961a.getClass();
        return new com.apple.android.music.settings2.model.b.a(strD, p042bi.n.P(new com.apple.android.music.settings2.model.b.AbstractC0601b[]{eVar, c0602b, c0602b2, c0602b3, new com.apple.android.music.settings2.model.b.AbstractC0601b.i(new N(C5143u0.f60970j, Boolean.TRUE), strD2, string, null, 24)}), null, 58);
    }

    private final com.apple.android.music.settings2.model.b.a getContentRestrictionsCategory(final p308oi.l<? super Boolean, Unit> onRestrictionClicked) {
        final boolean zBooleanValue = ((Boolean) ((x0) L0.f60523r.getValue()).getValue()).booleanValue();
        return new com.apple.android.music.settings2.model.b.a(C1362t.d(this, R.string.settings_restrictions, "getString(...)"), Bd.c.l(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.settings_content_restrictions, "getString(...)"), getApplication().getApplicationContext().getString(zBooleanValue ? R.string.settings_content_restrictions_on : R.string.settings_content_restrictions_off), false, null, null, new p308oi.a() { // from class: Sa.X
            @Override // p308oi.a
            public final Object invoke() {
                return SettingsViewModel.getContentRestrictionsCategory$lambda$13(onRestrictionClicked, zBooleanValue);
            }
        }, BR.sharedPlaylist)), null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getContentRestrictionsCategory$lambda$13(p308oi.l lVar, boolean z10) {
        lVar.invoke(Boolean.valueOf(z10));
        return Unit.f62964a;
    }

    private final com.apple.android.music.settings2.model.b.a getDataCategory(p308oi.a<Unit> onCellularDataClick) {
        String strD = C1362t.d(this, R.string.setting_data, "getString(...)");
        com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b c0602b = new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.setting_cellular_data, "getString(...)"), getApplication().getApplicationContext().getString(R.string.setting_cellular_data_summary), false, null, null, onCellularDataClick, BR.sharedPlaylist);
        String strD2 = C1362t.d(this, R.string.setting_cellular_data_saver, "getString(...)");
        String string = getApplication().getApplicationContext().getString(R.string.setting_cellular_data_saver_summary);
        C5143u0.f60961a.getClass();
        return new com.apple.android.music.settings2.model.b.a(strD, p042bi.o.t(c0602b, new com.apple.android.music.settings2.model.b.AbstractC0601b.i(new N(C5143u0.f60974o, Boolean.FALSE), strD2, string, null, 24)), null, 58);
    }

    private final com.apple.android.music.settings2.model.b.a getDiagnosticsCategory(p308oi.a<Unit> onDiagnosticsPrivacyClick, boolean showDebugSettings) {
        String strD = C1362t.d(this, R.string.diagnostics_automatic, "getString(...)");
        C5107c.f60731a.getClass();
        ArrayList arrayListV = p042bi.o.v(new com.apple.android.music.settings2.model.b.AbstractC0601b.i(new N(C5107c.f60714J, Boolean.TRUE), strD, null, new Bc.a(1), 12), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.diagnostics_about, "getString(...)"), null, false, null, null, onDiagnosticsPrivacyClick, 382));
        if (showDebugSettings) {
            arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.user_debug_setting_preference_title, "getString(...)"), null, false, null, null, onDiagnosticsPrivacyClick, 382));
        }
        return new com.apple.android.music.settings2.model.b.a(C1362t.d(this, R.string.diagnostics_title, "getString(...)"), arrayListV, null, 58);
    }

    public static /* synthetic */ com.apple.android.music.settings2.model.b.a getDiagnosticsCategory$default(SettingsViewModel settingsViewModel, p308oi.a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return settingsViewModel.getDiagnosticsCategory(aVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDiagnosticsCategory$lambda$17(boolean z10) {
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(z10);
        return Unit.f62964a;
    }

    private final com.apple.android.music.settings2.model.b.a getDisplayOptionsCategory(O2.e preferences, final p308oi.l<? super Integer, Unit> onThemeSelectionClicked, final p308oi.l<? super Integer, Unit> onLyricsSelectionClick, p308oi.a<Unit> onMotionClick) {
        C5107c.f60731a.getClass();
        O2.e.a<Integer> aVar = C5107c.f60759v;
        Integer num = (Integer) preferences.c(aVar);
        final int iIntValue = num != null ? num.intValue() : -1;
        O2.e.a<Integer> aVar2 = C5120i0.f60842i;
        Integer num2 = (Integer) preferences.c(aVar2);
        final int iIntValue2 = num2 != null ? num2.intValue() : C5120i0.f60843j;
        if (iIntValue2 == O.PRONUNCIATION.ordinal()) {
            iIntValue2 = O.TRANSLITERATION.ordinal();
        }
        return new com.apple.android.music.settings2.model.b.a(C1362t.d(this, R.string.settings_display_options, "getString(...)"), p042bi.o.t(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.settings_theme_title, "getString(...)"), getDisplayValueForOptions(getThemeOptions(), preferences, aVar, -1), false, null, null, new p308oi.a() { // from class: Sa.V
            @Override // p308oi.a
            public final Object invoke() {
                return SettingsViewModel.getDisplayOptionsCategory$lambda$15(onThemeSelectionClicked, iIntValue);
            }
        }, 506), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.motion_screen_setting, "getString(...)"), getApplication().getApplicationContext().getString(R.string.motion_screen_setting_summary), false, null, null, onMotionClick, BR.sharedPlaylist), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.lyrics_screen_setting, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_lyrics_larger_text_preference_title, getDisplayValueForOptions(getLyricsOptions(), preferences, aVar2, C5120i0.f60843j)), false, null, null, new p308oi.a() { // from class: Sa.W
            @Override // p308oi.a
            public final Object invoke() {
                return SettingsViewModel.getDisplayOptionsCategory$lambda$16(onLyricsSelectionClick, iIntValue2);
            }
        }, 506), new com.apple.android.music.settings2.model.b.AbstractC0601b.i(new N(C5107c.w, Boolean.FALSE), C1362t.d(this, R.string.setting_increase_contrast_message, "getString(...)"), getApplication().getApplicationContext().getString(R.string.setting_increase_contrast_description), null, 24)), null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDisplayOptionsCategory$lambda$15(p308oi.l lVar, int i10) {
        lVar.invoke(Integer.valueOf(i10));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDisplayOptionsCategory$lambda$16(p308oi.l lVar, int i10) {
        lVar.invoke(Integer.valueOf(i10));
        return Unit.f62964a;
    }

    private final String getDisplayValueForOptions(Q[] options, O2.e preferences, O2.e.a<Integer> preference, int defaultValue) {
        Q q2;
        Q q10;
        String str;
        Integer num;
        int iIntValue = (preferences == null || (num = (Integer) preferences.c(preference)) == null) ? defaultValue : num.intValue();
        int length = options.length;
        int i10 = 0;
        while (true) {
            q2 = null;
            if (i10 >= length) {
                q10 = null;
                break;
            }
            q10 = options[i10];
            if (kotlin.jvm.internal.l.c(q10.f19232a, Integer.valueOf(iIntValue))) {
                break;
            }
            i10++;
        }
        if (q10 != null && (str = q10.f19233b) != null) {
            return str;
        }
        for (Q q11 : options) {
            if (kotlin.jvm.internal.l.c(q11.f19232a, Integer.valueOf(defaultValue))) {
                q2 = q11;
                break;
            }
        }
        return q2 != null ? q2.f19233b : "";
    }

    private final com.apple.android.music.settings2.model.b.a getDownloadsCategory(p308oi.a<Unit> onDownloadedMusicClick, p308oi.a<Unit> onDownloadLocationClick, p308oi.a<Unit> onUpdateImagesClick, String downloadLocationSummary, boolean isSpatialAudioAvailable, boolean isSpatialAudioDownloadEnabled, boolean isPinsDownloadEnabled, boolean isPinsDownloadRowEnabled) {
        return new com.apple.android.music.settings2.model.b.a(C1362t.d(this, R.string.settings_download_category_title, "getString(...)"), p042bi.n.P(new com.apple.android.music.settings2.model.b.AbstractC0601b[]{new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.downloads, "getString(...)"), downloadLocationSummary, false, null, null, onDownloadLocationClick, BR.sharedPlaylist), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.settings_downloaded_music, "getString(...)"), null, false, null, null, onDownloadedMusicClick, 382), isSpatialAudioAvailable ? new com.apple.android.music.settings2.model.b.AbstractC0601b.e(isSpatialAudioDownloadEnabled, C1362t.d(this, R.string.setting_dolby_atmos_download_title, "getString(...)"), getApplication().getApplicationContext().getString(R.string.setting_dolby_atmos_download_summary), false, new l(1, C5143u0.f60961a, C5143u0.class, "setDolbyAtmosDownloadEnabled", "setDolbyAtmosDownloadEnabled(Z)V", 0), 8) : null, new com.apple.android.music.settings2.model.b.AbstractC0601b.e(isPinsDownloadEnabled, C1362t.d(this, R.string.setting_download_pins_title, "getString(...)"), null, isPinsDownloadRowEnabled, new m(1, this, SettingsViewModel.class, "setPinsDownloadEnabled", "setPinsDownloadEnabled(Z)V", 0), 4), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.setting_update_images, "getString(...)"), null, false, null, null, onUpdateImagesClick, 382)}), null, 58);
    }

    private final com.apple.android.music.settings2.model.b.a getLibraryCategory(p308oi.a<Unit> onTransferMusicPreferenceClicked, boolean isAddFavoritesToLibraryEnabled, boolean isAddPlaylistSongsToLibraryEnabled, boolean isMediaLibraryReady) {
        int i10 = 2;
        BagConfig bagConfigB = C1151a.b();
        ArrayList arrayListV = p042bi.o.v(new com.apple.android.music.settings2.model.b.AbstractC0601b.e(isAddPlaylistSongsToLibraryEnabled, C1362t.d(this, R.string.atpwatl_settings_title, "getString(...)"), getApplication().getApplicationContext().getString(R.string.atpwatl_rflwrp_playlist_tracks_settings_subtitle_on), isMediaLibraryReady, new n(1, this, SettingsViewModel.class, "setAddPlaylistSongsToLibraryEnabled", "setAddPlaylistSongsToLibraryEnabled(Z)V", 0)), new com.apple.android.music.settings2.model.b.AbstractC0601b.e(isAddFavoritesToLibraryEnabled, C1362t.d(this, R.string.favorite_tracks_settings_title, "getString(...)"), getApplication().getApplicationContext().getString(R.string.atpwatl_rflwrp_favorite_tracks_settings_subtitle_on), isMediaLibraryReady, new o(1, this, SettingsViewModel.class, "setAddFavoritesToLibraryEnabled", "setAddFavoritesToLibraryEnabled(Z)V", 0)));
        if (bagConfigB != null && bagConfigB.isMliEnabledServerSide()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(bagConfigB.getMliEntrySettingsTitle(), bagConfigB.getMliEntrySettingsSummary(), this._isMediaLibraryReady.getValue().booleanValue(), null, null, new I.Q(onTransferMusicPreferenceClicked, i10), 498));
            }
        }
        return new com.apple.android.music.settings2.model.b.a(C1362t.d(this, R.string.setting_library, "getString(...)"), arrayListV, null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getLibraryCategory$lambda$23(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    private final com.apple.android.music.settings2.model.b.a getPlaybackHistoryCategory(boolean isListeningHistoryEnabled, boolean isMediaLibraryReady) {
        return new com.apple.android.music.settings2.model.b.a(null, Bd.c.l(new com.apple.android.music.settings2.model.b.AbstractC0601b.e(isListeningHistoryEnabled, C1362t.d(this, R.string.setting_playback_listening_history_title, "getString(...)"), listeningHistorySummary(isListeningHistoryEnabled), isMediaLibraryReady, new p(1, this, SettingsViewModel.class, "setListeningHistoryEnabled", "setListeningHistoryEnabled(Z)V", 0))), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$10(int i10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$11(int i10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$6(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$7(int i10) {
        return Unit.f62964a;
    }

    private final com.apple.android.music.settings2.model.b.a getPrivacyCategory(p308oi.a<Unit> onDiagnosticsPrivacyClick) {
        String strD = C1362t.d(this, R.string.settings_privacy_section_header, "getString(...)");
        String strD2 = C1362t.d(this, R.string.settings_privacy_share_analytics, "getString(...)");
        C5107c.f60731a.getClass();
        return new com.apple.android.music.settings2.model.b.a(strD, p042bi.o.t(new com.apple.android.music.settings2.model.b.AbstractC0601b.i(new N(C5107c.f60743g, Boolean.FALSE), strD2, null, null, 28), new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.settings_about_diagnostics_privacy, "getString(...)"), null, false, null, null, onDiagnosticsPrivacyClick, 510)), null, 58);
    }

    private final com.apple.android.music.settings2.model.b.a getSignedOutAccountPreference() {
        return new com.apple.android.music.settings2.model.b.a(null, Bd.c.l(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.sign_in, "getString(...)"), null, false, null, null, new B(this, 3), 382)), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSignedOutAccountPreference$lambda$27(SettingsViewModel settingsViewModel) {
        C1699g.c(c0.a(settingsViewModel), null, null, settingsViewModel.new q(null), 3).G(new g1(3));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSignedOutAccountPreference$lambda$27$lambda$26(Throwable th2) {
        boolean z10 = th2 instanceof CancellationException;
        return Unit.f62964a;
    }

    private final com.apple.android.music.settings2.model.b.a getStreamingCacheCategory(O2.e preferences, final p308oi.l<? super Integer, Unit> onClick) {
        Q[] playbackCacheOptions;
        int length;
        int i10;
        Q q2;
        final int iIntValue = 200;
        try {
            C5143u0.f60961a.getClass();
            Integer num = (Integer) preferences.c(C5143u0.f60975p);
            if (num != null) {
                iIntValue = num.intValue();
            }
            while (true) {
                if (i10 >= length) {
                    q2 = null;
                    break;
                }
                q2 = playbackCacheOptions[i10];
                if (kotlin.jvm.internal.l.c(q2.f19232a, Integer.valueOf(iIntValue))) {
                    break;
                }
                i10++;
            }
        } catch (ClassCastException unused) {
        }
        playbackCacheOptions = getPlaybackCacheOptions();
        length = playbackCacheOptions.length;
        i10 = 0;
        String str = q2 != null ? q2.f19233b : null;
        if (str == null) {
            str = "";
        }
        return new com.apple.android.music.settings2.model.b.a(null, Bd.c.l(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(C1362t.d(this, R.string.cache_title, "getString(...)"), getApplication().getApplicationContext().getString(R.string.cache_subtitle, str), false, null, null, new p308oi.a() { // from class: Sa.S
            @Override // p308oi.a
            public final Object invoke() {
                return SettingsViewModel.getStreamingCacheCategory$lambda$25(onClick, iIntValue);
            }
        }, BR.sharedPlaylist)), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStreamingCacheCategory$lambda$25(p308oi.l lVar, int i10) {
        lVar.invoke(Integer.valueOf(i10));
        return Unit.f62964a;
    }

    private final String getTermsAndConditionsLink() {
        String strE = C1344j.e("tcs_applemusic_", Locale.getDefault().getLanguage(), "_", Locale.getDefault().getCountry(), ".html");
        String strC = j.c("tcs_applemusic_", Locale.getDefault().getLanguage(), ".html");
        String str = "file:///android_asset/tcs_applemusic_" + Locale.ENGLISH + ".html";
        try {
            String[] list = getApplication().getApplicationContext().getAssets().list("");
            if (list != null) {
                if (p042bi.n.N(list, strE)) {
                    return "file:///android_asset/" + strE;
                }
                if (p042bi.n.N(list, strC)) {
                    return "file:///android_asset/" + strC;
                }
            }
        } catch (IOException unused) {
        }
        return str;
    }

    private final com.apple.android.music.settings2.model.b getVersionPreference(PackageInfo packageInfo) {
        int i10 = Calendar.getInstance().get(1);
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.getDefault());
        NumberFormat numberFormat2 = NumberFormat.getInstance(Locale.ENGLISH);
        numberFormat.setGroupingUsed(false);
        numberFormat2.setGroupingUsed(false);
        long j10 = i10;
        String str = numberFormat.format(j10);
        String str2 = numberFormat2.format(j10);
        String string = getApplication().getApplicationContext().getString(R.string.settings_app_version_new, packageInfo.versionName, String.valueOf(packageInfo.getLongVersionCode()));
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String string2 = getApplication().getApplicationContext().getString(R.string.apple_copyright, Integer.valueOf(i10));
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        kotlin.jvm.internal.l.d(str);
        kotlin.jvm.internal.l.d(str2);
        return new com.apple.android.music.settings2.model.b.AbstractC0601b.j(string, Gj.w.B(string2, str, str2), 8);
    }

    private final String listeningHistorySummary(boolean isEnabled) {
        int i10;
        boolean zF = a1.f();
        if (isEnabled && zF) {
            i10 = R.string.setting_playback_listening_history_on_summary_u13;
        } else if (isEnabled) {
            i10 = R.string.setting_playback_listening_history_on_summary;
        } else {
            i10 = zF ? R.string.setting_playback_listening_history_off_summary_u13 : R.string.setting_playback_listening_history_off_summary;
        }
        return C1362t.d(this, i10, "getString(...)");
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
        kotlin.jvm.internal.l.f(mediaPlaybackPreferences, "getInstance(...)");
        Context applicationContext = getApplication().getApplicationContext();
        int crossFadeState = mediaPlaybackPreferences.getCrossFadeState();
        if (crossFadeState == 1) {
            int crossFadeDuration = mediaPlaybackPreferences.getCrossFadeDuration();
            String quantityString = applicationContext.getResources().getQuantityString(R.plurals.second, crossFadeDuration, Integer.valueOf(crossFadeDuration));
            kotlin.jvm.internal.l.d(quantityString);
            return quantityString;
        }
        if (crossFadeState != 2) {
            String string = applicationContext.getString(R.string.settings_crossfade_automatic_preference_title);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            return string;
        }
        String string2 = applicationContext.getString(R.string.settings_crossfade_off_preference_title);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        return string2;
    }

    private final boolean readListeningHistoryEnabled() {
        return !MediaPlaybackPreferences.getInstance().isPrivateListeningEnabled();
    }

    private final boolean readPinsDownloadEnabled() {
        return L6.a.d(getApplication().getApplicationContext()).f11624a.getBoolean("pins_download", false);
    }

    private final boolean readSpatialAudioAvailable() {
        BagConfig bagConfigB = C1151a.b();
        return ((bagConfigB != null && bagConfigB.isEnhancedAudioEnabled()) || MediaPlaybackPreferences.getInstance().isEnhancedAudioEnabled()) && AudioDeviceCapabilities.isDolbyAtmosAvailable(null);
    }

    private final boolean readSpatialAudioEnabled() {
        return MediaPlaybackPreferences.getInstance().getDolbyAtmosState() == DolbyAtmosState.ALWAYS_ON;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object refreshPinsDownloadRowEnabled(Continuation<? super Unit> continuation) {
        s sVar;
        j0<Boolean> j0Var;
        j0<Boolean> j0Var2;
        if (continuation instanceof s) {
            sVar = (s) continuation;
            int i10 = sVar.f49921d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f49921d = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(continuation);
            }
        } else {
            sVar = new s(continuation);
        }
        Object obj = sVar.f49919b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = sVar.f49921d;
        boolean z10 = true;
        if (i11 == 0) {
            p020ai.r.b(obj);
            j0Var = this._isPinsDownloadRowEnabled;
            if (this._isMediaLibraryReady.getValue().booleanValue()) {
                Y y10 = Y.f60604a;
                sVar.f49918a = j0Var;
                sVar.f49921d = 1;
                y10.getClass();
                Object objE = Y.j().e(Y.f60611h, Boolean.FALSE, sVar);
                if (objE == aVar) {
                    return aVar;
                }
                obj = objE;
                j0Var2 = j0Var;
            } else {
                z10 = false;
                j0Var2 = j0Var;
            }
            j0Var2.setValue(Boolean.valueOf(z10));
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j0Var2 = sVar.f49918a;
        p020ai.r.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            j0Var = j0Var2;
            z10 = false;
            j0Var2 = j0Var;
        }
        j0Var2.setValue(Boolean.valueOf(z10));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAddFavoritesToLibraryEnabled(boolean isEnabled) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        MediaLibrary.a behavior = isEnabled ? MediaLibrary.a.AddToFavoritesBehaviorAddToLibrary : MediaLibrary.a.AddToFavoritesBehaviorAddToFavoritesPlaylistOnly;
        Y y10 = Y.f60604a;
        kotlin.jvm.internal.l.g(behavior, "behavior");
        Y.f60604a.getClass();
        Y.j().h(Y.f60592D, Integer.valueOf(behavior.ordinal()));
        this._isAddFavoritesToLibraryEnabled.setValue(Boolean.valueOf(isEnabled));
        C1699g.c(c0.a(this), null, null, new t(mediaLibraryD0, behavior, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAddPlaylistSongsToLibraryEnabled(boolean isEnabled) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        MediaLibrary.b bVar = isEnabled ? MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary : MediaLibrary.b.AddToPlaylistBehaviorAddToPlaylistOnly;
        Y.q(bVar);
        this._isAddPlaylistSongsToLibraryEnabled.setValue(Boolean.valueOf(isEnabled));
        C1699g.c(c0.a(this), null, null, new u(mediaLibraryD0, bVar, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setListeningHistoryEnabled(boolean isEnabled) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        MediaPlaybackPreferences.getInstance().setPrivateListeningEnabled(!isEnabled);
        this._isListeningHistoryEnabled.setValue(Boolean.valueOf(isEnabled));
        C1699g.c(c0.a(this), null, null, new v(mediaLibraryD0, isEnabled, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPinsDownloadEnabled(boolean isEnabled) {
        L6.a.d(getApplication().getApplicationContext()).c(isEnabled);
        this._isPinsDownloadEnabled.setValue(Boolean.valueOf(isEnabled));
    }

    private final void setSpatialAudioState(DolbyAtmosState state) {
        MediaPlaybackPreferences.getInstance().setDolbyAtmosState(state);
        this._isSpatialAudioEnabled.setValue(Boolean.valueOf(state == DolbyAtmosState.ALWAYS_ON));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit signIn$lambda$28(Throwable th2) {
        boolean z10 = th2 instanceof CancellationException;
        return Unit.f62964a;
    }

    public final void confirmSpatialAudioEnabled() {
        this._isSpatialAudioConfirmShown.setValue(Boolean.FALSE);
        setSpatialAudioState(DolbyAtmosState.ALWAYS_ON);
    }

    public final void dismissSpatialAudioConfirm() {
        this._isSpatialAudioConfirmShown.setValue(Boolean.FALSE);
    }

    public final x0<String> getCrossFadeSummary() {
        return this.crossFadeSummary;
    }

    public final Q[] getDownloadCellularOptions() {
        return new Q[]{new Q(0, C1362t.d(this, R.string.settings_download_high_quality, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_download_high_quality_description)), new Q(1, C1362t.d(this, R.string.settings_download_fast_downloads, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_download_fast_downloads_description))};
    }

    public final x0<String> getDownloadLocationSummary() {
        return this.downloadLocationSummary;
    }

    public final Q[] getDownloadWifiOptions() {
        return new Q[]{new Q(0, C1362t.d(this, R.string.settings_download_high_quality, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_download_high_quality_description)), new Q(1, C1362t.d(this, R.string.settings_download_fast_downloads, "getString(...)"), getApplication().getApplicationContext().getString(R.string.settings_download_fast_downloads_description))};
    }

    public final Q[] getLyricsOptions() {
        return new Q[]{new Q(Integer.valueOf(O.LYRICS.ordinal()), C1362t.d(this, R.string.settings_larger_lyrics_option_title, "getString(...)"), null), new Q(Integer.valueOf(O.TRANSLITERATION.ordinal()), C1362t.d(this, R.string.settings_larger_pronunciation_option_title, "getString(...)"), null)};
    }

    public final Q[] getPlaybackCacheOptions() {
        return new Q[]{new Q(0, "0 MB", null), new Q(200, "200 MB", null), new Q(500, "500 MB", null), new Q(Integer.valueOf(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), "1 GB", null), new Q(2000, "2 GB", null), new Q(5000, "5 GB", null)};
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(boolean isOnline, p308oi.a<Unit> onAudioQualityClicked, p308oi.a<Unit> onCrossFadeClick, p308oi.a<Unit> onEqualizerClick, p308oi.a<Unit> onDownloadedMusicClick, p308oi.a<Unit> onDownloadLocationClick, p308oi.a<Unit> onUpdateImagesClick, p308oi.a<Unit> onCellularDataClick, p308oi.l<? super Boolean, Unit> onRestrictionClicked, p308oi.q<? super String, ? super String, ? super String, Unit> onWebLinkClicked, p308oi.l<? super String, Unit> onExternalLinkClicked, p308oi.a<Unit> onDiagnosticsPrivacyClick, p308oi.l<? super Integer, Unit> onThemeSelectionClicked, p308oi.a<Unit> onTransferMusicPreferenceClicked, p308oi.a<Unit> onMotionClick, p308oi.l<? super Integer, Unit> onLyricsSelectionClick, p308oi.l<? super Integer, Unit> onPlaybackCacheClicked, String crossFadeSummary, boolean isSpatialAudioAvailable, boolean isSpatialAudioEnabled, boolean isSpatialAudioDownloadEnabled, String downloadLocationSummary, boolean isListeningHistoryEnabled, boolean isPinsDownloadEnabled, boolean isPinsDownloadRowEnabled, boolean isAddFavoritesToLibraryEnabled, boolean isAddPlaylistSongsToLibraryEnabled, boolean isMediaLibraryReady) {
        ArrayList arrayList;
        O2.e eVar;
        SettingsViewModel settingsViewModel = this;
        kotlin.jvm.internal.l.g(onAudioQualityClicked, "onAudioQualityClicked");
        kotlin.jvm.internal.l.g(onCrossFadeClick, "onCrossFadeClick");
        kotlin.jvm.internal.l.g(onEqualizerClick, "onEqualizerClick");
        kotlin.jvm.internal.l.g(onDownloadedMusicClick, "onDownloadedMusicClick");
        kotlin.jvm.internal.l.g(onDownloadLocationClick, "onDownloadLocationClick");
        kotlin.jvm.internal.l.g(onUpdateImagesClick, "onUpdateImagesClick");
        kotlin.jvm.internal.l.g(onCellularDataClick, "onCellularDataClick");
        kotlin.jvm.internal.l.g(onRestrictionClicked, "onRestrictionClicked");
        kotlin.jvm.internal.l.g(onWebLinkClicked, "onWebLinkClicked");
        kotlin.jvm.internal.l.g(onExternalLinkClicked, "onExternalLinkClicked");
        kotlin.jvm.internal.l.g(onDiagnosticsPrivacyClick, "onDiagnosticsPrivacyClick");
        kotlin.jvm.internal.l.g(onThemeSelectionClicked, "onThemeSelectionClicked");
        kotlin.jvm.internal.l.g(onTransferMusicPreferenceClicked, "onTransferMusicPreferenceClicked");
        kotlin.jvm.internal.l.g(onMotionClick, "onMotionClick");
        kotlin.jvm.internal.l.g(onLyricsSelectionClick, "onLyricsSelectionClick");
        kotlin.jvm.internal.l.g(onPlaybackCacheClicked, "onPlaybackCacheClicked");
        kotlin.jvm.internal.l.g(crossFadeSummary, "crossFadeSummary");
        kotlin.jvm.internal.l.g(downloadLocationSummary, "downloadLocationSummary");
        ArrayList arrayList2 = new ArrayList();
        O2.e value = settingsViewModel._preferencesStateFlow.getValue();
        if (value == null) {
            return x.f36258a;
        }
        if (A.b.g()) {
            arrayList2.add(settingsViewModel.getLibraryCategory(onTransferMusicPreferenceClicked, isAddFavoritesToLibraryEnabled, isAddPlaylistSongsToLibraryEnabled, isMediaLibraryReady));
            arrayList = arrayList2;
            eVar = value;
            arrayList.add(settingsViewModel.getAudioCategory(onAudioQualityClicked, onCrossFadeClick, onEqualizerClick, crossFadeSummary, isSpatialAudioAvailable, isSpatialAudioEnabled));
            settingsViewModel = this;
            arrayList.add(settingsViewModel.getDownloadsCategory(onDownloadedMusicClick, onDownloadLocationClick, onUpdateImagesClick, downloadLocationSummary, isSpatialAudioAvailable, isSpatialAudioDownloadEnabled, isPinsDownloadEnabled, isPinsDownloadRowEnabled));
            arrayList.add(settingsViewModel.getDataCategory(onCellularDataClick));
            arrayList.add(settingsViewModel.getStreamingCacheCategory(eVar, onPlaybackCacheClicked));
            arrayList.add(settingsViewModel.getPlaybackHistoryCategory(isListeningHistoryEnabled, isMediaLibraryReady));
            arrayList.add(settingsViewModel.getContentRestrictionsCategory(onRestrictionClicked));
        } else {
            arrayList = arrayList2;
            eVar = value;
            if (isOnline) {
                arrayList.add(settingsViewModel.getSignedOutAccountPreference());
            }
        }
        arrayList.add(settingsViewModel.getDisplayOptionsCategory(eVar, onThemeSelectionClicked, onLyricsSelectionClick, onMotionClick));
        arrayList.add(getDiagnosticsCategory$default(settingsViewModel, onDiagnosticsPrivacyClick, false, 2, null));
        if (isOnline) {
            arrayList.add(settingsViewModel.getAboutCategory(onWebLinkClicked, onExternalLinkClicked));
        }
        PackageInfo packageInfo = settingsViewModel.packageInfo;
        kotlin.jvm.internal.l.f(packageInfo, "packageInfo");
        arrayList.add(settingsViewModel.getVersionPreference(packageInfo));
        return arrayList;
    }

    public final x0<O2.e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC1832g<Boolean> getSignInFinished() {
        return this.signInFinished;
    }

    public final Q[] getThemeOptions() {
        return new Q[]{new Q(-1, C1362t.d(this, R.string.settings_appearance_theme_system, "getString(...)"), null), new Q(2, C1362t.d(this, R.string.settings_appearance_theme_dark, "getString(...)"), null), new Q(1, C1362t.d(this, R.string.settings_appearance_theme_light, "getString(...)"), null)};
    }

    public final x0<Boolean> isAddFavoritesToLibraryEnabled() {
        return this.isAddFavoritesToLibraryEnabled;
    }

    public final x0<Boolean> isAddPlaylistSongsToLibraryEnabled() {
        return this.isAddPlaylistSongsToLibraryEnabled;
    }

    public final x0<Boolean> isListeningHistoryEnabled() {
        return this.isListeningHistoryEnabled;
    }

    public final x0<Boolean> isMediaLibraryReady() {
        return this.isMediaLibraryReady;
    }

    public final x0<Boolean> isPinsDownloadEnabled() {
        return this.isPinsDownloadEnabled;
    }

    public final x0<Boolean> isPinsDownloadRowEnabled() {
        return this.isPinsDownloadRowEnabled;
    }

    public final x0<Boolean> isSpatialAudioAvailable() {
        return this.isSpatialAudioAvailable;
    }

    public final x0<Boolean> isSpatialAudioConfirmShown() {
        return this.isSpatialAudioConfirmShown;
    }

    public final x0<Boolean> isSpatialAudioDownloadEnabled() {
        return this.isSpatialAudioDownloadEnabled;
    }

    public final x0<Boolean> isSpatialAudioEnabled() {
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
                j0<Boolean> j0Var = this._isMediaLibraryReady;
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                j0Var.setValue(Boolean.valueOf(mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()));
            }
            if (!this._isPinsDownloadRowEnabled.getValue().booleanValue()) {
                C1699g.c(c0.a(this), null, null, new r(null), 3);
            }
            if (this._isMediaLibraryReady.getValue().booleanValue()) {
                return;
            }
            j0<Boolean> j0Var2 = this._isMediaLibraryReady;
            MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD1 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD1).isReady()) {
                z10 = true;
            }
            j0Var2.setValue(Boolean.valueOf(z10));
        }
    }

    public final void signIn() {
        C1699g.c(c0.a(this), null, null, new w(null), 3).G(new Ck.J(2));
    }
}
